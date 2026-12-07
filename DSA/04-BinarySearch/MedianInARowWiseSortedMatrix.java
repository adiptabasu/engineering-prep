/**
 * GeeksforGeeks: Median in a row-wise sorted Matrix
 * https://www.geeksforgeeks.org/problems/median-in-a-row-wise-sorted-matrix1527/1
 *
 * Problem:
 * Given an R x C matrix mat (where R and C are odd, so R * C is odd) in which
 * every row is sorted in non-decreasing order, find the median of all R * C
 * elements without flattening and sorting the matrix.
 *
 * Approach:
 * Binary-search the value range [minVal, maxVal], where minVal is the minimum
 * across column 0 and maxVal is the maximum across the last column. For each
 * candidate value mid, count how many elements across all rows are <= mid
 * using an upper-bound binary search per row.
 *
 * Key insight / invariant:
 * - Threshold (`count(<= x) > (R * C) / 2`):
 *   With an odd number of elements, the median has (R * C) / 2 elements before
 *   it in sorted order (so at least (R * C) / 2 + 1 elements are <= median).
 *   When `leftElementCount <= required`, mid is too small (`low = mid + 1`);
 *   otherwise mid may be the median (`high = mid - 1`). At exit, `low` is the
 *   smallest integer x with count(<= x) > (R * C) / 2.
 * - Why `low` is guaranteed to exist inside `mat`:
 *   `count(<= x)` is a step function that only increases when x reaches a
 *   value present in `mat`. Between two consecutive matrix values, the count
 *   stays flat, so the very first integer crossing the threshold must be an
 *   actual matrix element (including when the median appears multiple times).
 * - Per-row count (`upperBoundIndex`):
 *   Searching column indices [0, cols - 1] for the first index strictly
 *   greater than target gives `upperBoundIndex` (defaulting to `cols` if all
 *   elements are <= target), which directly equals the count of elements <=
 *   target in that row.
 *
 * Complexity:
 * O(R * log C * log(maxVal - minVal)) time; O(1) auxiliary space.
 */
public class MedianInARowWiseSortedMatrix {

    public int median(int[][] mat) {
        int low = Integer.MAX_VALUE;
        int high = Integer.MIN_VALUE;
        for (int i = 0; i < mat.length; i++) {
            low = Math.min(low, mat[i][0]);
            high = Math.max(high, mat[i][mat[i].length - 1]);
        }

        int requiredNumberOfElementsToLeft = (mat.length * mat[0].length) / 2;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            int leftElementCount = smallerThanEqualCount(mat, mid);

            // Median is the smallest value whose <= count strictly exceeds half.
            if (leftElementCount <= requiredNumberOfElementsToLeft) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return low;
    }

    /**
     * Counts how many elements across all sorted rows are <= target by finding
     * each row's upper bound (first index strictly greater than target).
     */
    private int smallerThanEqualCount(int[][] matrix, int target) {
        int count = 0;

        for (int i = 0; i < matrix.length; i++) {
            int upperBoundIndex = matrix[i].length;
            int low = 0;
            int high = matrix[i].length - 1;

            while (low <= high) {
                int mid = low + (high - low) / 2;
                if (matrix[i][mid] > target) {
                    upperBoundIndex = mid;
                    high = mid - 1;
                } else {
                    low = mid + 1;
                }
            }

            // Indices [0, upperBoundIndex - 1] are all <= target.
            count += upperBoundIndex;
        }

        return count;
    }
}
