import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Queue;

/**
 * LeetCode 199: Binary Tree Right Side View (Striver L24)
 * https://leetcode.com/problems/binary-tree-right-side-view/
 *
 * Mirror companion (GeeksforGeeks): Left View of Binary Tree
 * https://practice.geeksforgeeks.org/problems/left-view-of-binary-tree/1
 *
 * Problem:
 * Imagine standing on the right side of a binary tree and looking left. Return
 * the values of the nodes visible from top to bottom (one node per depth level).
 *
 * Approaches included:
 * 1. Reverse-preorder DFS (`rightSideViewRecursive` — main method):
 *    - Recurse `right` before `left`, tracking `level`.
 *    - Add `node.val` only when `result.size() == level` (the first node ever
 *      visited at that depth).
 * 2. Level-order BFS (`rightSideViewIterative`):
 *    - Use explicit `ArrayDeque` FIFO calls (`addLast` / `removeFirst`).
 *    - Snapshot `currentSize = processingQueue.size()` and record
 *      `processingQueue.getLast().val` before draining the level.
 *
 * Mirror trick for Left View:
 * - DFS: swap the two recursive calls (`left` before `right`).
 * - BFS: change `processingQueue.getLast().val` to `processingQueue.getFirst().val`.
 *
 * Key insight / invariant:
 * - DFS: Because every depth `0 .. level - 1` adds exactly one entry before
 *   depth `level` is first reached, `result.size() == level` holds once per
 *   depth. Visiting `right` before `left` guarantees the first visit is the
 *   rightmost node at that depth.
 * - BFS: At the start of every outer iteration, `processingQueue` holds the
 *   entire current level strictly left-to-right (front to back), so `getLast()`
 *   is always the rightmost node.
 *
 * Pitfalls & edge cases:
 * - Forgetting to call `rightSideViewRecursive(root, 0, result)` in the entry
 *   method.
 * - In `ArrayDeque`, `push()` adds to the front (`addFirst`), the same end
 *   `removeFirst()` reads from—mixing levels and breaking `getLast()`. Always
 *   use `addLast()` / `removeFirst()` (or `offer()` / `poll()`).
 * - Left subtree deeper than right subtree (e.g. `[1, 2, 3, 4]` -> `[1, 3, 4]`):
 *   a naive "follow only `node.right`" loop misses node `4`.
 * - Empty tree (`root == null`): returns `[]`.
 *
 * Complexity (both approaches):
 * - Time: O(n) — every node is visited once.
 * - Auxiliary space (excluding the O(H) output list):
 *   - DFS: O(H) recursion stack — O(log n) on balanced/complete trees, O(n) on
 *     skewed trees.
 *   - BFS: O(W) queue width — O(n) on complete trees (~n/2 bottom level), O(1)
 *     on skewed trees.
 *   - Choose DFS on wide complete trees; BFS on very deep skewed trees (avoids
 *     stack overflow).
 */
public class BinaryTreeRightSideView {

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
     * Entry method delegating to reverse-preorder DFS (O(n) time, O(H) stack space).
     */
    public List<Integer> rightSideView(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        rightSideViewRecursive(root, 0, result);
        return result;
    }

    private void rightSideViewRecursive(TreeNode node, int level, List<Integer> result) {
        if (node == null) {
            return;
        }

        // First node visited at `level` while going right-first is the rightmost node.
        if (result.size() == level) {
            result.add(node.val);
        }
        rightSideViewRecursive(node.right, level + 1, result);
        rightSideViewRecursive(node.left, level + 1, result);
    }

    /**
     * Iterative FIFO BFS recording the last node of each level before draining it
     * (O(n) time, O(W) queue space).
     */
    public List<Integer> rightSideViewBfs(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        rightSideViewIterative(root, result);
        return result;
    }

    private void rightSideViewIterative(TreeNode root, List<Integer> result) {
        ArrayDeque<TreeNode> processingQueue = new ArrayDeque<>();
        if (root != null) {
            processingQueue.addLast(root);
        }

        while (!processingQueue.isEmpty()) {
            int currentSize = processingQueue.size();
            // Queue holds this level left-to-right, so the back element is rightmost.
            result.add(processingQueue.getLast().val);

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
            BinaryTreeRightSideView sol,
            String name,
            TreeNode root,
            List<Integer> expected) {
        List<Integer> dfsRes = sol.rightSideView(root);
        List<Integer> bfsRes = sol.rightSideViewBfs(root);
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
        BinaryTreeRightSideView sol = new BinaryTreeRightSideView();

        verifyCase(sol, "Empty tree", buildTree(), Arrays.asList());
        verifyCase(sol, "Single node", buildTree(1), Arrays.asList(1));
        verifyCase(
                sol,
                "Complete 3-level",
                buildTree(1, 2, 3, 4, 5, 6, 7),
                Arrays.asList(1, 3, 7));
        verifyCase(
                sol,
                "Deeper left subtree",
                buildTree(1, 2, 3, 4),
                Arrays.asList(1, 3, 4));
        verifyCase(
                sol,
                "LC Example 1",
                buildTree(1, 2, 3, null, 5, null, 4),
                Arrays.asList(1, 3, 4));
        verifyCase(
                sol,
                "Left-only skewed",
                buildTree(1, 2, null, 3),
                Arrays.asList(1, 2, 3));
    }
}
