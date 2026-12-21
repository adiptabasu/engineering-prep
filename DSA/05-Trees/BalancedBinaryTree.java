import java.util.ArrayDeque;
import java.util.Queue;

/**
 * LeetCode 110: Balanced Binary Tree
 * https://leetcode.com/problems/balanced-binary-tree/
 *
 * Problem:
 * Given a binary tree, determine if it is height-balanced: for every node in
 * the tree, the height difference between its left and right subtrees is at
 * most 1 (`|height(left) - height(right)| <= 1`).
 *
 * Approach:
 * Bottom-up postorder DFS with `-1` imbalance sentinel (`isBalanced` /
 * `getDfsHeight`):
 * 1. Base case: `node == null` has height `0`.
 * 2. Compute `leftHeight = getDfsHeight(node.left)`. If `leftHeight == -1`,
 *    propagate `-1` immediately (short-circuit without visiting `node.right`).
 * 3. Compute `rightHeight = getDfsHeight(node.right)`. If `rightHeight == -1`,
 *    propagate `-1` immediately.
 * 4. If `Math.abs(leftHeight - rightHeight) > 1`, return `-1`.
 * 5. Otherwise return `Math.max(leftHeight, rightHeight) + 1`.
 *
 * Key insight / invariant:
 * - Encoding "imbalanced" as `-1` (since valid subtree heights are >= 0) lets
 *   each node return both its height and balance status in a single postorder
 *   pass, avoiding the O(n^2) cost of calling `maxDepth` repeatedly at every
 *   node in a top-down check.
 * - Whenever any subtree violates `|left - right| <= 1`, `-1` bubbles straight
 *   up to the root (`getDfsHeight(root) != -1` becomes `false`).
 *
 * Edge cases:
 * - Empty tree (`root == null`): returns `0 != -1` -> `true`.
 * - Single-node tree (`[1]`): both children return `0`, `|0 - 0| <= 1` -> `true`.
 * - Locally balanced root with an imbalanced subtree deeper down: caught at the
 *   imbalanced subtree and propagated upward via `-1`.
 *
 * Complexity:
 * - Time: O(n) — every node is visited at most once (and short-circuits once
 *   `-1` is detected on a left subtree).
 * - Auxiliary space: O(H) call-stack space (O(log n) balanced, O(n) skewed).
 */
public class BalancedBinaryTree {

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

    /**
     * Bottom-up O(n) DFS returning true iff no subtree returns sentinel -1.
     */
    public boolean isBalanced(TreeNode root) {
        return getDfsHeight(root) != -1;
    }

    private int getDfsHeight(TreeNode node) {
        if (node == null) {
            return 0;
        }

        int leftHeight = getDfsHeight(node.left);
        if (leftHeight == -1) {
            return -1;
        }

        int rightHeight = getDfsHeight(node.right);
        if (rightHeight == -1) {
            return -1;
        }

        if (Math.abs(leftHeight - rightHeight) > 1) {
            return -1;
        }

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
            BalancedBinaryTree sol, String name, Integer[] input, boolean expected) {
        boolean actual = sol.isBalanced(buildTree(input));
        System.out.println((actual == expected ? "PASS" : "FAIL")
                + " | " + name + " | got=" + actual + " expected=" + expected);
    }

    public static void main(String[] args) {
        BalancedBinaryTree sol = new BalancedBinaryTree();

        verifyCase(sol, "LC Example 3 (empty)", new Integer[] {}, true);
        verifyCase(sol, "Single node", new Integer[] {1}, true);
        verifyCase(sol, "LC Example 1 (balanced)", new Integer[] {3, 9, 20, null, null, 15, 7}, true);
        verifyCase(sol, "LC Example 2 (imbalanced)", new Integer[] {1, 2, 2, 3, 3, null, null, 4, 4}, false);
        verifyCase(sol, "Symmetric deep imbalance", new Integer[] {1, 2, 2, 3, null, null, 3, 4, null, null, 4}, false);
    }
}
