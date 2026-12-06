/**
 * LeetCode 74: Search a 2D Matrix
 * https://leetcode.com/problems/search-a-2d-matrix/
 *
 * Problem:
 * Given an m x n integer matrix where each row is sorted in non-decreasing
 * order and the first integer of each row is greater than the last integer of
 * the previous row, determine whether target is present in O(log(m * n)) time.
 *
 * Approach:
 * Because each row continues strictly after the previous row ends, reading the
 * matrix row by row yields one sorted sequence of length m * n. Binary-search
 * the virtual 1D index range [0, m * n - 1] and translate each midpoint back
 * into 2D coordinates without allocating extra space.
 *
 * Key insight / invariant:
 * - Coordinate mapping (`mid / columnNumber` and `mid % columnNumber`):
 *   Every full row contains `columnNumber` elements, so `mid / columnNumber`
 *   counts completed rows (row index) and `mid % columnNumber` gives the
 *   offset within that row (column index). Dividing or modding by `rowNumber`
 *   would misalign rows and go out of bounds on non-square matrices.
 * - Alternative: binary-search the row first (by row start or end), then
 *   binary-search within that row; both run in O(log m + log n) = O(log(m * n)).
 *
 * Edge cases:
 * - 1x1, single-row, or single-column matrices work directly under the same
 *   [0, m * n - 1] mapping.
 * - LeetCode 74 guarantees 1 <= m, n <= 100, so rowNumber * columnNumber fits
 *   in int without overflow.
 *
 * Complexity:
 * O(log(m * n)) time; O(1) auxiliary space.
 */
public class SearchA2DMatrix {

    public boolean searchMatrix(int[][] matrix, int target) {
        int rowNumber = matrix.length;
        int columnNumber = matrix[0].length;
        int low = 0;
        int high = (rowNumber * columnNumber) - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            // Divide and mod by columnNumber (row width), not rowNumber.
            int row = mid / columnNumber;
            int col = mid % columnNumber;

            if (matrix[row][col] == target) {
                return true;
            } else if (matrix[row][col] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return false;
    }
}
