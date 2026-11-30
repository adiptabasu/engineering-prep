/**
 * LeetCode 774: Minimize Max Distance to Gas Station
 * https://leetcode.com/problems/minimize-max-distance-to-gas-station/
 * GeeksforGeeks: Minimize Max Distance to Gas Station
 * https://www.geeksforgeeks.org/problems/minimize-max-distance-to-gas-station/1
 * (Note: LeetCode names the entry method minmaxGasDist; GeeksforGeeks names it minMaxDist.)
 *
 * Problem:
 * Given a sorted array stations of existing gas station coordinates and an
 * integer k, add k new gas stations anywhere on the highway (including at
 * non-integer positions) to minimize the maximum distance between adjacent
 * stations. Return this minimum possible maximum distance (within 1e-6).
 *
 * Approach:
 * Binary-search the allowed maximum gap d over the continuous range [0, maxGap].
 * For a candidate d, greedily count how many new stations each existing interval
 * requires so every sub-gap is <= d, and check whether the total is <= k.
 *
 * Continuous search & eps notes:
 * - Scientific notation: 1e-7 means 1 * 10^-7 = 0.0000001 (one step finer than
 *   the 1e-6 = 0.000001 tolerance required by LeetCode/GfG, giving rounding safety).
 * - Why not low <= high with mid +/- 1: because stations can sit at fractional
 *   coordinates (e.g., stations = [1, 2], k = 1 -> answer 0.5), jumping by 1
 *   skips valid real answers, while high = mid / low = mid with low <= high
 *   would loop indefinitely. Stopping when high - low <= eps halves the range
 *   until both bounds agree beyond the required precision.
 * - Invariant & return value: low starts infeasible (0.0 for distinct stations)
 *   and only moves to infeasible midpoints; high starts feasible (max adjacent
 *   gap needs 0 new stations) and only moves to feasible midpoints. Thus the true
 *   optimum d* stays in (low, high], so returning high is always feasible and
 *   within eps of d*.
 *
 * Limits / bounds:
 * - Lower bound (0.0): new stations at real coordinates can shrink gaps below 1,
 *   so starting at 1 would miss answers in (0, 1).
 * - Upper bound (max adjacent gap, initialized to 0.0): adding 0 stations
 *   already achieves the largest initial gap, and initializing high = 0.0
 *   handles single-station inputs safely.
 *
 * Counting new stations per gap:
 * - To break a gap of length L into pieces <= d, we need ceil(L / d) pieces,
 *   which requires ceil(L / d) - 1 interior stations.
 * - Using floor(L / d) or (int) (L / d) overcounts exact multiples by 1
 *   (e.g., L = 1.0, d = 0.5 -> 2 pieces need 1 interior station, not 2).
 * - Comparing numberOfPlacements > stationsToAdd before casting to int avoids
 *   integer clamping/overflow if L / d is very large for tiny midpoints.
 *
 * Complexity:
 * O(n log(M / eps)) time, where M is the largest initial gap (~50 iterations
 * for M <= 10^8 and eps = 1e-7); O(1) auxiliary space.
 */
public class MinimizeMaxDistanceToGasStation {

    public double minMaxDist(int[] stations, int k) {
        double low = 0d;
        double high = 0d;
        for (int i = 1; i < stations.length; i++) {
            double currentDiff = stations[i] - stations[i - 1];
            high = Math.max(high, currentDiff);
        }

        // 1e-7 (0.0000001) provides one extra decimal digit of margin for 1e-6 judges.
        double eps = 1e-7;
        while (high - low > eps) {
            double mid = low + (high - low) / 2.0;
            if (isMaxGapPossible(stations, k, mid)) {
                // mid is feasible; shrink upper bound while keeping mid in range.
                high = mid;
            } else {
                low = mid;
            }
        }

        return high;
    }

    /**
     * Returns whether at most stationsToAdd new stations suffice so every
     * adjacent distance is <= currentMaxGapValue.
     */
    private boolean isMaxGapPossible(
            int[] stations, int stationsToAdd, double currentMaxGapValue) {
        for (int i = 1; i < stations.length; i++) {
            double thisGap = stations[i] - stations[i - 1];
            if (thisGap > currentMaxGapValue) {
                double numberOfPlacements =
                        Math.ceil(thisGap / currentMaxGapValue) - 1;
                if (numberOfPlacements > stationsToAdd) {
                    return false;
                }
                stationsToAdd -= (int) numberOfPlacements;
            }
        }

        return true;
    }
}
