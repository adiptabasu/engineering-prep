import java.util.ArrayDeque;
import java.util.Queue;

/**
 * LeetCode 572: Subtree of Another Tree
 * https://leetcode.com/problems/subtree-of-another-tree/
 *
 * Problem:
 * Given the roots of two binary trees `root` and `subRoot`, return `true` if
 * there is a subtree of `root` with the same structure and node values as
 * `subRoot`, and `false` otherwise. A subtree of `root` consists of a node in
 * `root` and all of its descendants.
 *
 * Approach:
 * Traversal combined with Same Tree check (`isSubtree` / `isSameTree`):
 * 1. Base cases in `isSubtree(root, subRoot)`:
 *    - If `subRoot == null`, return `true` (checked first so an empty
 *      `subRoot` is also a valid subtree of an empty `root`).
 *    - Else if `root == null`, return `false`.
 * 2. If `isSameTree(root, subRoot)` is `true`, return `true`.
 * 3. Otherwise recurse: `isSubtree(root.left, subRoot) || isSubtree(root.right, subRoot)`.
 *
 * Key insight / invariant:
 * - Ordering `subRoot == null` before `root == null` ensures `(null, null)`
 *   returns `true` while `(null, non-null)` returns `false`.
 * - `isSameTree` requires both trees to end in `null` at the exact same
 *   positions, rejecting partial matches where `root` has extra children.
 *
 * Edge cases:
 * - Empty `subRoot` (`subRoot == null`): returns `true`.
 * - Empty `root` with non-empty `subRoot`: returns `false`.
 * - Partial match with extra descendant (e.g., `root = [3, 4, 5, 1, 2, null, null, null, null, 0]`
 *   and `subRoot = [4, 1, 2]`): rejected because `2`'s child `0` vs `null` fails `isSameTree`.
 * - Duplicate candidate roots: an earlier failed `isSameTree` does not stop
 *   searching deeper left/right subtrees.
 *
 * Complexity:
 * - Time: O(n * m) worst case, where `n = |root|` and `m = |subRoot|` (each of
 *   up to `n` nodes in `root` can trigger an `isSameTree` check of up to `m`
 *   nodes, e.g., when many values match until the leaves).
 * - Auxiliary space: O(H_n) call-stack space (`isSubtree` uses up to `H_n`
 *   frames and `isSameTree` adds at most the remaining height down `root`, so
 *   peak stack depth is bounded by `H_n`: O(log n) balanced, O(n) skewed).
 */
public class SubtreeOfAnotherTree {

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
     * Recursive DFS + Same Tree check (O(n * m) worst-case time, O(H_n) stack space).
     */
    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
        // Check subRoot == null before root == null so empty matches empty.
        if (subRoot == null) {
            return true;
        } else if (root == null) {
            return false;
        }

        if (isSameTree(root, subRoot)) {
            return true;
        }

        return isSubtree(root.left, subRoot) || isSubtree(root.right, subRoot);
    }

    private boolean isSameTree(TreeNode node, TreeNode subRoot) {
        if (node == null && subRoot == null) {
            return true;
        } else if (node != null && subRoot != null && node.val == subRoot.val) {
            return isSameTree(node.left, subRoot.left)
                    && isSameTree(node.right, subRoot.right);
        }
        return false;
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
            SubtreeOfAnotherTree sol,
            String name,
            Integer[] rootVals,
            Integer[] subVals,
            boolean expected) {
        boolean actual = sol.isSubtree(buildTree(rootVals), buildTree(subVals));
        System.out.println((actual == expected ? "PASS" : "FAIL")
                + " | " + name + " | got=" + actual + " expected=" + expected);
    }

    public static void main(String[] args) {
        SubtreeOfAnotherTree sol = new SubtreeOfAnotherTree();

        verifyCase(sol, "Both empty", new Integer[] {}, new Integer[] {}, true);
        verifyCase(sol, "Empty root, non-empty sub", new Integer[] {}, new Integer[] {1}, false);
        verifyCase(
                sol,
                "LC Example 1 (match)",
                new Integer[] {3, 4, 5, 1, 2},
                new Integer[] {4, 1, 2},
                true);
        verifyCase(
                sol,
                "LC Example 2 (extra child fails)",
                new Integer[] {3, 4, 5, 1, 2, null, null, null, null, 0},
                new Integer[] {4, 1, 2},
                false);
        verifyCase(
                sol,
                "Repeated root value match deeper down",
                new Integer[] {1, 1},
                new Integer[] {1},
                true);
    }
}
