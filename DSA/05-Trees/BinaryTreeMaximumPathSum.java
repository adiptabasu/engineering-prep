import java.util.ArrayDeque;
import java.util.Queue;

/**
 * LeetCode 124: Binary Tree Maximum Path Sum
 * https://leetcode.com/problems/binary-tree-maximum-path-sum/
 *
 * Problem:
 * A path in a binary tree is a sequence of nodes where each pair of adjacent
 * nodes has an edge, and no node appears more than once. A path need not pass
 * through the root, and must contain at least one node. Return the maximum
 * path sum of any non-empty path.
 *
 * Approach:
 * Bottom-up postorder DFS (`maxPathSum` / `maximumPathSum`):
 * 1. Initialize `maxSum = Integer.MIN_VALUE` (and reset per call so one
 *    instance can safely run multiple local test cases).
 * 2. In `maximumPathSum(node)`:
 *    - Base case: `node == null` contributes `0`.
 *    - Clamp each child's best downward gain to `0`:
 *      `leftSum = Math.max(0, maximumPathSum(node.left))`
 *      `rightSum = Math.max(0, maximumPathSum(node.right))`
 *    - Update the global best with a path bending through `node`:
 *      `maxSum = Math.max(maxSum, node.val + leftSum + rightSum)`
 *    - Return the best single downward branch extending from `node` to its
 *      parent: `node.val + Math.max(leftSum, rightSum)`.
 *
 * Key insight / invariant:
 * - Two-sided bend vs. single upward branch: at `node`, a path can join both
 *   `leftSum` and `rightSum` through `node`, so `maxSum` considers
 *   `node.val + leftSum + rightSum`. However, `node`'s parent can extend at
 *   most one branch through `node`, so only `node.val + Math.max(leftSum, rightSum)`
 *   is returned upward.
 * - Why `maxSum = Integer.MIN_VALUE` (not `0`): a valid path must contain at
 *   least one node; on `[-3]`, `0` would wrongly beat `-3`.
 * - Why clamp child gains with `Math.max(0, ...)`: unlike tree heights (>= 0),
 *   a child subtree can have a negative best sum (e.g., `[2, -1]`). Clamping
 *   negative child gains to `0` drops unhelpful branches while keeping
 *   `node.val` itself unclamped so single negative nodes still update `maxSum`.
 *
 * Edge cases:
 * - Single negative node (`[-3]`): returns `-3`.
 * - Positive node with negative child (`[2, -1]`): drops `-1` and returns `2`.
 * - Negative root bridging positive subtrees (`[-10, 9, 20, null, null, 15, 7]`):
 *   best path `15 -> 20 -> 7 = 42` skips `-10`.
 *
 * Complexity:
 * - Time: O(n) — each node is visited once in postorder.
 * - Auxiliary space: O(H) call-stack space (O(log n) balanced, O(n) skewed).
 */
public class BinaryTreeMaximumPathSum {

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

    public int maxSum = Integer.MIN_VALUE;

    /**
     * Bottom-up O(n) postorder DFS (O(H) auxiliary call-stack space).
     */
    public int maxPathSum(TreeNode root) {
        // Reset per call so reusing one instance in tests does not leak state.
        maxSum = Integer.MIN_VALUE;
        maximumPathSum(root);
        return maxSum;
    }

    private int maximumPathSum(TreeNode node) {
        if (node == null) {
            return 0;
        }

        // Ignore negative child branches since any path can stop at `node`.
        int leftSum = Math.max(0, maximumPathSum(node.left));
        int rightSum = Math.max(0, maximumPathSum(node.right));

        maxSum = Math.max(maxSum, node.val + leftSum + rightSum);
        return node.val + Math.max(leftSum, rightSum);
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
            BinaryTreeMaximumPathSum sol, String name, Integer[] input, int expected) {
        int actual = sol.maxPathSum(buildTree(input));
        System.out.println((actual == expected ? "PASS" : "FAIL")
                + " | " + name + " | got=" + actual + " expected=" + expected);
    }

    public static void main(String[] args) {
        BinaryTreeMaximumPathSum sol = new BinaryTreeMaximumPathSum();

        verifyCase(sol, "Single negative node", new Integer[] {-3}, -3);
        verifyCase(sol, "Drop negative child", new Integer[] {2, -1}, 2);
        verifyCase(sol, "LC Example 1", new Integer[] {1, 2, 3}, 6);
        verifyCase(sol, "LC Example 2", new Integer[] {-10, 9, 20, null, null, 15, 7}, 42);
        verifyCase(sol, "All negative multi-node", new Integer[] {-2, -1, -3}, -1);
    }
}
