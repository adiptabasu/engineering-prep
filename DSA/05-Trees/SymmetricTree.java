import java.util.ArrayDeque;
import java.util.Queue;

/**
 * LeetCode 101: Symmetric Tree
 * https://leetcode.com/problems/symmetric-tree/
 *
 * Problem:
 * Given the `root` of a binary tree, check whether it is a mirror of itself
 * (symmetric around its center).
 *
 * Approach:
 * Mirror recursive DFS (`isSymmetric` / `isSymmetricHelper`):
 * 1. Guard `root == null` -> `true` (an empty tree is symmetric).
 * 2. Compare `root.left` and `root.right` via `isSymmetricHelper(left, right)`:
 *    - If either `left == null` or `right == null`, return `left == right`.
 *    - If `left.val != right.val`, return `false`.
 *    - Recurse on both mirror pairs:
 *      `isSymmetricHelper(left.left, right.right)` (outer pair)
 *      `&& isSymmetricHelper(left.right, right.left)` (inner pair).
 *
 * Key insight / invariant:
 * - Mirror symmetry reduces to a modified Same Tree check where child pairs
 *   cross over (`(left.left, right.right)` and `(left.right, right.left)`).
 * - Why time is O(n) (not O(H)): even though pairs advance together, both
 *   outer and inner subtrees are explored, visiting up to all `n` nodes once.
 * - Why space is O(H) (not O(W)): recursive DFS holds only one active
 *   mirror path on the call stack at a time (`O(H)`), unlike an iterative BFS
 *   queue which holds a full level (`O(W)`).
 *
 * Edge cases:
 * - Empty tree (`root == null`): returns `true` without dereferencing `root`.
 * - Single-node tree (`[1]`): `left == null && right == null` -> `true`.
 * - Identical non-mirrored subtrees (e.g., `[1, 2, 2, null, 3, null, 3]`):
 *   caught by `(left.left, right.right)` comparing `null` with `3` -> `false`.
 *
 * Complexity:
 * - Time: O(n) — each node is visited in at most one pair check.
 * - Auxiliary space: O(H) call-stack space (O(log n) balanced; up to O(n) on
 *   a symmetric V-shaped tree with height n/2; an asymmetric single-chain
 *   skewed tree stops at depth 1 in O(1)).
 */
public class SymmetricTree {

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
     * Mirror recursive DFS (O(n) time, O(H) auxiliary call-stack space).
     */
    public boolean isSymmetric(TreeNode root) {
        if (root == null) {
            return true;
        }
        return isSymmetricHelper(root.left, root.right);
    }

    private boolean isSymmetricHelper(TreeNode left, TreeNode right) {
        if (left == null || right == null) {
            return left == right;
        }

        if (left.val != right.val) {
            return false;
        }

        return isSymmetricHelper(left.left, right.right)
                && isSymmetricHelper(left.right, right.left);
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
            SymmetricTree sol, String name, Integer[] input, boolean expected) {
        boolean actual = sol.isSymmetric(buildTree(input));
        System.out.println((actual == expected ? "PASS" : "FAIL")
                + " | " + name + " | got=" + actual + " expected=" + expected);
    }

    public static void main(String[] args) {
        SymmetricTree sol = new SymmetricTree();

        verifyCase(sol, "Empty tree", new Integer[] {}, true);
        verifyCase(sol, "Single node", new Integer[] {1}, true);
        verifyCase(sol, "LC Example 1 (symmetric)", new Integer[] {1, 2, 2, 3, 4, 4, 3}, true);
        verifyCase(sol, "LC Example 2 (not mirrored)", new Integer[] {1, 2, 2, null, 3, null, 3}, false);
        verifyCase(sol, "Value mismatch", new Integer[] {1, 2, 3}, false);
    }
}
