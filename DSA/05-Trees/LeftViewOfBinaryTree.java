import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Queue;

/**
 * GeeksforGeeks: Left View of Binary Tree (Striver L24)
 * https://practice.geeksforgeeks.org/problems/left-view-of-binary-tree/1
 *
 * Mirror companion (LeetCode 199): Binary Tree Right Side View
 * https://leetcode.com/problems/binary-tree-right-side-view/
 *
 * Note: GeeksforGeeks uses `ArrayList<Integer> leftView(Node root)` with
 * `node.data`; this local reference file uses `TreeNode` with `node.val` to
 * match the rest of `05-Trees`.
 *
 * Problem:
 * Imagine standing on the left side of a binary tree and looking right. Return
 * the values of the nodes visible from top to bottom (one node per depth level).
 *
 * Approaches included:
 * 1. Preorder DFS (`leftSideViewRecursive` — main method):
 *    - Recurse `left` before `right`, tracking `level`.
 *    - Add `node.val` only when `result.size() == level` (the first node ever
 *      visited at that depth).
 * 2. Level-order BFS (`leftSideViewIterative`):
 *    - Use explicit `ArrayDeque` FIFO calls (`addLast` / `removeFirst`).
 *    - Snapshot `currentSize = processingQueue.size()` and record
 *      `processingQueue.getFirst().val` before draining the level.
 *
 * Mirror trick vs. Right Side View:
 * - DFS: visit `left` before `right` (instead of `right` before `left`).
 * - BFS: read `getFirst().val` (instead of `getLast().val`).
 *
 * Key insight / invariant:
 * - DFS: Because every depth `0 .. level - 1` adds exactly one entry before
 *   depth `level` is first reached, `result.size() == level` holds once per
 *   depth. Visiting `left` before `right` guarantees the first visit is the
 *   leftmost node at that depth.
 * - BFS: At the start of every outer iteration, `processingQueue` holds the
 *   entire current level strictly left-to-right (front to back), so `getFirst()`
 *   is always the leftmost node.
 *
 * Pitfalls & edge cases:
 * - Right subtree deeper than left subtree (e.g. `[1, 2, 3, null, null, null, 4]`
 *   -> `[1, 2, 4]`): a naive "follow only `node.left`" loop misses node `4`.
 * - Empty tree (`root == null`): returns `[]`.
 * - Single-node and skewed trees.
 *
 * Complexity (both approaches):
 * - Time: O(n) — every node is visited once.
 * - Auxiliary space (excluding the O(H) output list):
 *   - DFS: O(H) recursion stack — O(log n) balanced/complete, O(n) skewed.
 *   - BFS: O(W) queue width — O(n) complete (~n/2 bottom level), O(1) skewed.
 */
public class LeftViewOfBinaryTree {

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
     * Entry method delegating to preorder DFS (O(n) time, O(H) stack space).
     */
    public List<Integer> leftSideView(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        leftSideViewRecursive(root, 0, result);
        return result;
    }

    private void leftSideViewRecursive(TreeNode node, int level, List<Integer> result) {
        if (node == null) {
            return;
        }

        // First node visited at `level` while going left-first is the leftmost node.
        if (result.size() == level) {
            result.add(node.val);
        }
        leftSideViewRecursive(node.left, level + 1, result);
        leftSideViewRecursive(node.right, level + 1, result);
    }

    /**
     * Iterative FIFO BFS recording the first node of each level before draining it
     * (O(n) time, O(W) queue space).
     */
    public List<Integer> leftSideViewBfs(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        leftSideViewIterative(root, result);
        return result;
    }

    private void leftSideViewIterative(TreeNode root, List<Integer> result) {
        ArrayDeque<TreeNode> processingQueue = new ArrayDeque<>();
        if (root != null) {
            processingQueue.addLast(root);
        }

        while (!processingQueue.isEmpty()) {
            int currentSize = processingQueue.size();
            // Queue holds this level left-to-right, so the front element is leftmost.
            result.add(processingQueue.getFirst().val);

            for (int i = 0; i < currentSize; i++) {
                TreeNode currentElement = processingQueue.removeFirst();
                if (currentElement.left != null) {
                    processingQueue.addLast(currentElement.left);
                }
                if (currentElement.right != null) {
                    processingQueue.addLast(currentElement.right);
                }
            }
        }
    }

    // -------------------------------------------------------------------------
    // Local test harness
    // -------------------------------------------------------------------------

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
            LeftViewOfBinaryTree sol,
            String name,
            TreeNode root,
            List<Integer> expected) {
        List<Integer> dfsRes = sol.leftSideView(root);
        List<Integer> bfsRes = sol.leftSideViewBfs(root);
        boolean ok = dfsRes.equals(expected) && bfsRes.equals(expected);
        System.out.println((ok ? "PASS" : "FAIL") + " | " + name + " -> " + dfsRes);
        if (!ok) {
            throw new AssertionError(name
                    + " expected=" + expected
                    + " dfs=" + dfsRes
                    + " bfs=" + bfsRes);
        }
    }

    public static void main(String[] args) {
        LeftViewOfBinaryTree sol = new LeftViewOfBinaryTree();

        verifyCase(sol, "Empty tree", buildTree(), Arrays.asList());
        verifyCase(sol, "Single node", buildTree(1), Arrays.asList(1));
        verifyCase(
                sol,
                "Complete 3-level",
                buildTree(1, 2, 3, 4, 5, 6, 7),
                Arrays.asList(1, 2, 4));
        verifyCase(
                sol,
                "Deeper right subtree",
                buildTree(1, 2, 3, null, null, null, 4),
                Arrays.asList(1, 2, 4));
        verifyCase(
                sol,
                "Right-only skewed",
                buildTree(1, null, 2, null, 3),
                Arrays.asList(1, 2, 3));
    }
}
