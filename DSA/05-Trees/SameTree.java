import java.util.ArrayDeque;
import java.util.Queue;

/**
 * LeetCode 100: Same Tree
 * https://leetcode.com/problems/same-tree/
 *
 * Problem:
 * Given the roots of two binary trees `p` and `q`, return `true` if they are
 * structurally identical and all corresponding nodes have the same value, and
 * `false` otherwise.
 *
 * Approach:
 * Dual-root recursive preorder DFS (`isSameTree`):
 * 1. Unified null base case: if either `p == null` or `q == null`, return
 *    `p == q` (`true` only when both are `null`, `false` when only one is).
 * 2. Otherwise, verify `p.val == q.val`, then recursively compare
 *    `(p.left, q.left)` and `(p.right, q.right)` with short-circuit `&&`.
 *
 * Key insight / invariant:
 * - Two trees are identical at `(p, q)` if and only if both are `null`, or
 *   both are non-null with equal values and identical left and right subtrees.
 * - Checking `p == null || q == null` and returning `p == q` collapses both
 *   terminal cases ("both empty" and "structure mismatch") into one branch.
 * - Using `&&` guarantees early termination on the first value or structural
 *   mismatch without traversing deeper into differing subtrees.
 *
 * Edge cases:
 * - Both trees empty (`p == null && q == null`): returns `true`.
 * - One tree empty and the other non-empty: returns `false`.
 * - Same multiset of values with swapped left/right structure (e.g., `[1, 2]`
 *   vs `[1, null, 2]`): caught by the one-null check and returns `false`.
 *
 * Complexity:
 * - Time: O(min(n, m)) where `n` and `m` are node counts of `p` and `q` (O(n)
 *   when trees match), since recursion stops at the shallower branch or first
 *   mismatch.
 * - Auxiliary space: O(min(H_p, H_q)) call-stack space (O(log n) for balanced
 *   trees, O(n) for skewed trees).
 */
public class SameTree {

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
     * Recursive dual-tree DFS (O(min(n, m)) time, O(min(H_p, H_q)) stack space).
     */
    public boolean isSameTree(TreeNode p, TreeNode q) {
        // Covers both-null (true) and single-null structural mismatch (false).
        if (p == null || q == null) {
            return p == q;
        }

        return (p.val == q.val)
                && isSameTree(p.left, q.left)
                && isSameTree(p.right, q.right);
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
            SameTree sol, String name, Integer[] pVals, Integer[] qVals, boolean expected) {
        boolean actual = sol.isSameTree(buildTree(pVals), buildTree(qVals));
        System.out.println((actual == expected ? "PASS" : "FAIL")
                + " | " + name + " | got=" + actual + " expected=" + expected);
    }

    public static void main(String[] args) {
        SameTree sol = new SameTree();

        verifyCase(sol, "Both empty", new Integer[] {}, new Integer[] {}, true);
        verifyCase(sol, "One empty", new Integer[] {1}, new Integer[] {}, false);
        verifyCase(sol, "LC Example 1 (identical)", new Integer[] {1, 2, 3}, new Integer[] {1, 2, 3}, true);
        verifyCase(sol, "LC Example 2 (mirrored structure)", new Integer[] {1, 2}, new Integer[] {1, null, 2}, false);
        verifyCase(sol, "LC Example 3 (value mismatch)", new Integer[] {1, 2, 1}, new Integer[] {1, 1, 2}, false);
    }
}
