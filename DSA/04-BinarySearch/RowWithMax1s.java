/**
 * GeeksforGeeks: Row with max 1s
 * https://www.geeksforgeeks.org/problems/row-with-max-1s0023/1
 *
 * Problem:
 * Given a binary matrix arr (n x m) where every row is sorted in non-decreasing
 * order (all 0s followed by all 1s), return the 0-based index of the first row
 * containing the maximum number of 1s, or -1 if no row contains a 1.
 *
 * Approach:
 * For each row, use lower-bound binary search to find the index of the first 1
 * (`row[mid] >= 1`). Because every element from that index onward is 1, the
 * count of 1s in the row is `row.length - lowerBoundIndex`.
 *
 * Key invariants & edge cases:
 * - All-zero row: `lowerBound` returns its initialized fallback `row.length`,
 *   yielding `row.length - row.length = 0` ones.
 * - All-zero matrix & tie-breaking: initializing `max1Count = 0` and
 *   `returnIndex = -1`, then updating only on strict `max1Count < numberOf1s`,
 *   both leaves `returnIndex = -1` when all counts are 0 and preserves the
 *   earliest row index on ties.
 * - Alternative note: a top-right staircase scan (stepping left on 1s and down
 *   on 0s) achieves O(n + m) time, whereas row-wise binary search takes
 *   O(n log m) (which can be faster when m >> n).
 *
 * Complexity:
 * O(n log m) time for an n x m matrix; O(1) auxiliary space.
 */
public class RowWithMax1s {

    public int rowWithMax1s(int[][] arr) {
        int max1Count = 0;
        int returnIndex = -1;

        for (int i = 0; i < arr.length; i++) {
            int lowerBoundValue = lowerBound(arr[i]);
            int numberOf1s = arr[i].length - lowerBoundValue;

            // Strict < preserves -1 on all-zero rows and keeps the first row on ties.
            if (max1Count < numberOf1s) {
                max1Count = numberOf1s;
                returnIndex = i;
            }
        }

        return returnIndex;
    }

    /**
     * Returns the index of the first 1 in a sorted binary row, or row.length
     * if the row contains no 1s.
     */
    private int lowerBound(int[] row) {
        int lowerBoundIndex = row.length;
        int low = 0;
        int high = lowerBoundIndex - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (row[mid] >= 1) {
                // mid is a 1; save it and search left for an earlier 1.
                lowerBoundIndex = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        return lowerBoundIndex;
    }
}
