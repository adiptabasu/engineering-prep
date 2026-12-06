/**
 * LeetCode 240: Search a 2D Matrix II
 * https://leetcode.com/problems/search-a-2d-matrix-ii/
 *
 * Problem:
 * Given an m x n integer matrix where each row is sorted left-to-right and
 * each column is sorted top-to-bottom, determine whether target exists in the
 * matrix. Unlike Search a 2D Matrix (LeetCode 74), adjacent rows can overlap
 * in value, so the matrix does not flatten into one sorted 1D array.
 *
 * Approach:
 * Start at the top-right corner `(0, columnNumbers - 1)` and walk down/left:
 * - If `matrix[row][col] == target`, return true.
 * - If `matrix[row][col] < target`, move down (`row++`).
 * - If `matrix[row][col] > target`, move left (`col--`).
 *
 * Key invariant / why it works:
 * At `(row, col)`, rows above `row` and columns right of `col` have already
 * been ruled out:
 * - Because row `row` is sorted ascending, `matrix[row][col]` is the maximum
 *   remaining element in row `row`. When `matrix[row][col] < target`, no
 *   element to its left can reach `target`, so `row++` safely eliminates row `row`.
 * - Because column `col` is sorted ascending, `matrix[row][col]` is the minimum
 *   remaining element in column `col`. When `matrix[row][col] > target`, no
 *   element below it can equal `target`, so `col--` safely eliminates column `col`.
 * Top-left `(0, 0)` and bottom-right `(m - 1, n - 1)` do not give a unique
 * elimination direction because both neighbors move in the same direction;
 * bottom-left `(m - 1, 0)` is symmetric to top-right.
 *
 * Complexity:
 * O(m + n) time (at most m row increments and n column decrements); O(1)
 * auxiliary space.
 */
public class SearchA2DMatrixII {

    public boolean searchMatrix(int[][] matrix, int target) {
        int rowNumbers = matrix.length;
        int columnNumbers = matrix[0].length;
        int row = 0;
        int col = columnNumbers - 1;

        while (row < rowNumbers && col >= 0) {
            if (matrix[row][col] == target) {
                return true;
            } else if (matrix[row][col] < target) {
                // Everything left in this row is <= matrix[row][col] < target.
                row++;
            } else {
                // Everything below in this column is >= matrix[row][col] > target.
                col--;
            }
        }

        return false;
    }
}
