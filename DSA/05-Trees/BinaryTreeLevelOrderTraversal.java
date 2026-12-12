import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Queue;

/**
 * LeetCode 102: Binary Tree Level Order Traversal
 * https://leetcode.com/problems/binary-tree-level-order-traversal/
 *
 * Problem:
 * Given the root of a binary tree, return the level order traversal of its
 * nodes' values (from left to right, level by level).
 *
 * Approach:
 * Queue-based Breadth-First Search (BFS):
 * 1. Guard `if (root != null)` before offering `root` to an `ArrayDeque` queue.
 * 2. On each outer iteration, snapshot `currentSize = queue.size()` so only the
 *    nodes belonging to the current level are polled in the inner loop.
 * 3. For each polled node, enqueue its non-null `left` and `right` children
 *    (which belong to the next level) and append `val` to `currentLevelElements`.
 *
 * Key insight / invariant:
 * - Snapshotting `currentSize = queue.size()` at the start of each level
 *   guarantees level separation even while next-level children are appended to
 *   the back of the same FIFO queue.
 *
 * Edge cases:
 * - Empty tree (`root == null`): returns `[]` without pushing `null` into
 *   `ArrayDeque` (which forbids `null` elements).
 * - Single-node, complete, and skewed trees.
 *
 * Complexity:
 * - Time: O(n) — every node is enqueued and polled exactly once.
 * - Auxiliary space: O(W) where W is the maximum tree width (up to ~n/2 = O(n)
 *   on the bottom level of a complete tree, vs O(1) on a skewed tree),
 *   excluding the O(n) output list.
 */
public class BinaryTreeLevelOrderTraversal {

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
     * Level-by-level BFS using a snapshot of queue size per layer (O(n) time, O(W) space).
     */
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> resultList = new ArrayList<>();

        Queue<TreeNode> queue = new ArrayDeque<>();
        if (root != null) {
            queue.offer(root);
        }

        while (!queue.isEmpty()) {
            // Snapshot only the nodes currently in this level before enqueuing children.
            int currentSize = queue.size();
            List<Integer> currentLevelElements = new ArrayList<>();

            for (int i = 0; i < currentSize; i++) {
                TreeNode elementProcessing = queue.poll();
                if (elementProcessing.left != null) {
                    queue.offer(elementProcessing.left);
                }
                if (elementProcessing.right != null) {
                    queue.offer(elementProcessing.right);
                }
                currentLevelElements.add(elementProcessing.val);
            }
            resultList.add(currentLevelElements);
        }

        return resultList;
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
            BinaryTreeLevelOrderTraversal sol,
            String name,
            TreeNode root,
            List<List<Integer>> expected) {
        List<List<Integer>> actual = sol.levelOrder(root);
        boolean ok = actual.equals(expected);
        System.out.println((ok ? "PASS" : "FAIL") + " | " + name + " -> " + actual);
    }

    public static void main(String[] args) {
        BinaryTreeLevelOrderTraversal sol = new BinaryTreeLevelOrderTraversal();

        verifyCase(sol, "Empty tree", buildTree(), Arrays.asList());
        verifyCase(sol, "Single node", buildTree(1), Arrays.asList(Arrays.asList(1)));
        verifyCase(
                sol,
                "LC Example 1",
                buildTree(3, 9, 20, null, null, 15, 7),
                Arrays.asList(Arrays.asList(3), Arrays.asList(9, 20), Arrays.asList(15, 7)));
        verifyCase(
                sol,
                "Left-skewed",
                buildTree(1, 2, null, 3),
                Arrays.asList(Arrays.asList(1), Arrays.asList(2), Arrays.asList(3)));
    }
}
