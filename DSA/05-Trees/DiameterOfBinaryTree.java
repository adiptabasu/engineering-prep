import java.util.ArrayDeque;
import java.util.Queue;

/**
 * LeetCode 543: Diameter of Binary Tree
 * https://leetcode.com/problems/diameter-of-binary-tree/
 *
 * Problem:
 * Given the root of a binary tree, return the length of its diameter — the
 * length (in number of edges) of the longest path between any two nodes in the
 * tree. This path may or may not pass through the root.
 *
 * Approach:
 * Bottom-up postorder DFS (`diameterOfBinaryTree` / `getCurrentMaxDiameter`):
 * 1. Reset `maxDiameter = 0` at the start of each call so reusing the same
 *    instance across multiple inputs does not leak prior state.
 * 2. In `getCurrentMaxDiameter(node)`:
 *    - Base case: `node == null` returns height `0`.
 *    - Compute `leftHeight` and `rightHeight` recursively.
 *    - Update `maxDiameter = Math.max(maxDiameter, leftHeight + rightHeight)`.
 *    - Return `Math.max(leftHeight, rightHeight) + 1` to the parent.
 *
 * Key insight / invariant:
 * - Returning node-count height (`0` for `null`, `1` for a leaf) means
 *   `leftHeight` equals the exact number of edges from `node` down to the
 *   deepest leaf in `node.left`, and likewise for `rightHeight`.
 * - Therefore `leftHeight + rightHeight` is the exact edge count of the longest
 *   path bending through `node` (no `- 1` adjustment needed), whereas the
 *   parent can only extend one side (`Math.max(leftHeight, rightHeight) + 1`).
 * - Decoupling the returned value (best single downward branch) from the
 *   global accumulator (best two-sided bend at `node`) solves the problem in
 *   one pass instead of recomputing heights at every node in O(n^2).
 *
 * Edge cases:
 * - Empty tree (`root == null`) or single-node tree (`[1]`): diameter is `0`.
 * - Diameter strictly inside a subtree (does not pass through `root`): still
 *   captured because `maxDiameter` is updated at every visited node.
 *
 * Complexity:
 * - Time: O(n) — each node is visited once in postorder.
 * - Auxiliary space: O(H) call-stack space (O(log n) balanced, O(n) skewed).
 */
public class DiameterOfBinaryTree {

    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode() {
        }

        TreeNode(int val) {
            this.val = val;
        }

        TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }

    public int maxDiameter = 0;

    /**
     * Bottom-up O(n) postorder DFS (O(H) auxiliary call-stack space).
     */
    public int diameterOfBinaryTree(TreeNode root) {
        // Reset state so multiple calls on one instance remain independent.
        maxDiameter = 0;
        getCurrentMaxDiameter(root);
        return maxDiameter;
    }

    private int getCurrentMaxDiameter(TreeNode node) {
        if (node == null) {
            return 0;
        }

        int leftHeight = getCurrentMaxDiameter(node.left);
        int rightHeight = getCurrentMaxDiameter(node.right);

        maxDiameter = Math.max(maxDiameter, leftHeight + rightHeight);
        return Math.max(leftHeight, rightHeight) + 1;
    }

    private static TreeNode buildTree(Integer... vals) {
        if (vals == null || vals.length == 0 || vals[0] == null) {
            return null;
        }
        TreeNode root = new TreeNode(vals[0]);
        Queue<TreeNode> queue = new ArrayDeque<>();
        queue.offer(root);
        int i = 1;
        while (!queue.isEmpty() && i < vals.length) {
            TreeNode curr = queue.poll();
            if (i < vals.length && vals[i] != null) {
                curr.left = new TreeNode(vals[i]);
                queue.offer(curr.left);
            }
            i++;
            if (i < vals.length && vals[i] != null) {
                curr.right = new TreeNode(vals[i]);
                queue.offer(curr.right);
            }
            i++;
        }
        return root;
    }

    private static void verifyCase(
            DiameterOfBinaryTree sol, String name, Integer[] input, int expected) {
        int actual = sol.diameterOfBinaryTree(buildTree(input));
        System.out.println((actual == expected ? "PASS" : "FAIL")
                + " | " + name + " | got=" + actual + " expected=" + expected);
    }

    public static void main(String[] args) {
        DiameterOfBinaryTree sol = new DiameterOfBinaryTree();

        verifyCase(sol, "Empty tree", new Integer[] {}, 0);
        verifyCase(sol, "Single node", new Integer[] {1}, 0);
        verifyCase(sol, "LC Example 2 (two nodes)", new Integer[] {1, 2}, 1);
        verifyCase(sol, "LC Example 1", new Integer[] {1, 2, 3, 4, 5}, 3);
        verifyCase(
                sol,
                "Diameter inside left subtree (skips root)",
                new Integer[] {1, 2, null, 3, 4, 5, null, null, 6, 7, null, null, 8},
                4);
    }
}
