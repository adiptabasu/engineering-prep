/**
 * LeetCode 1901: Find a Peak Element II
 * https://leetcode.com/problems/find-a-peak-element-ii/
 *
 * Problem:
 * Given an m x n integer matrix mat where no two adjacent cells are equal and
 * cells outside the grid are treated as -1, return [row, col] of any peak
 * element (strictly greater than its four cardinal neighbors) in O(m log n) or
 * O(n log m) time.
 *
 * Approach:
 * Binary-search over column indices [0, cols - 1]. For a candidate column mid,
 * scan down the column to find the row `maxElementRowIndex` holding the largest
 * value in that column, then compare it with its left and right neighbors in
 * the same row.
 *
 * Key insight / invariant:
 * - Why up/down checks are unnecessary: because `mat[maxElementRowIndex][mid]`
 *   is the maximum in column `mid` and adjacent values are distinct, it is
 *   already strictly larger than its up and down neighbors.
 * - Why half the columns can be discarded: if `mat[maxElementRowIndex][mid]` is
 *   not a peak, say its left neighbor `mat[maxElementRowIndex][mid - 1]` is
 *   larger, then that left neighbor is strictly greater than every value in
 *   column `mid`. Walking from it along strictly increasing neighbors can never
 *   cross back into column `mid`, so a peak is guaranteed inside [low, mid - 1].
 *   The right side (`mid + 1` to `high`) is symmetric.
 * - Row vs. column indexing: changing the first index (`mat[r ± 1][c]`) moves
 *   vertically (up/down); changing the second index (`mat[r][c ± 1]`) moves
 *   horizontally (left/right).
 *
 * Edge cases:
 * - Boundary columns (`mid == 0` or `mid == mat[0].length - 1`) use `-1` for
 *   out-of-bounds neighbors, matching the perimeter definition.
 * - 1x1, single-row, and single-column grids work directly with `high = cols - 1`.
 *
 * Complexity:
 * O(m log n) time for an m x n matrix (log n column steps, O(m) column scan);
 * O(1) auxiliary space.
 */
public class FindPeakElementII {

    public int[] findPeakGrid(int[][] mat) {
        int[] peakElement = {-1, -1};
        int low = 0;
        int high = mat[0].length - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            // Find the maximum in column mid, so up/down neighbors are already smaller.
            int maxElementRowIndex = 0;
            for (int i = 1; i < mat.length; i++) {
                if (mat[i][mid] > mat[maxElementRowIndex][mid]) {
                    maxElementRowIndex = i;
                }
            }

            // Check horizontal neighbors (same row, column mid +/- 1).
            int leftElementValue = mid == 0 ? -1 : mat[maxElementRowIndex][mid - 1];
            boolean isLeftElementSmaller = mat[maxElementRowIndex][mid] > leftElementValue;

            int rightElementValue =
                    mid == mat[0].length - 1 ? -1 : mat[maxElementRowIndex][mid + 1];
            boolean isRightElementSmaller = mat[maxElementRowIndex][mid] > rightElementValue;

            if (isLeftElementSmaller && isRightElementSmaller) {
                peakElement[0] = maxElementRowIndex;
                peakElement[1] = mid;
                break;
            } else if (!isLeftElementSmaller) {
                // Left neighbor beats the entire column mid; a peak exists in [low, mid - 1].
                high = mid - 1;
            } else {
                // Right neighbor beats the entire column mid; a peak exists in [mid + 1, high].
                low = mid + 1;
            }
        }

        return peakElement;
    }
}
