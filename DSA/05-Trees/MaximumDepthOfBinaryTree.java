import java.util.ArrayDeque;
import java.util.Queue;

/**
 * LeetCode 104: Maximum Depth of Binary Tree
 * https://leetcode.com/problems/maximum-depth-of-binary-tree/
 *
 * Problem:
 * Given the root of a binary tree, return its maximum depth — the number of
 * nodes along the longest path from the root node down to the farthest leaf
 * node. (An empty tree has depth 0.)
 *
 * Approach:
 * Three equivalent implementations are included:
 * 1. Bottom-up recursive DFS (`maxDepth`): ask each child subtree for its
 *    height and return `1 + Math.max(leftDepth, rightDepth)` (equivalent to
 *    `Math.max(leftDepth + 1, rightDepth + 1)`), with `0` for `null`.
 * 2. Top-down recursive DFS (`maxDepthTopDown` / `getMaxDepthRecursive`):
 *    carry `currentDepth` (number of non-null ancestors seen above `node`,
 *    starting at `0` for `root`) down to children, returning `currentDepth`
 *    when `node == null`.
 * 3. Iterative BFS (`maxDepthBFS`): use an `ArrayDeque` queue (guarded by
 *    `root != null`), snapshot `queue.size()` before each level, increment
 *    `depth` once per level, and enqueue non-null children.
 *
 * Key insight / invariant:
 * - Bottom-up vs. top-down: bottom-up recursion returns the height of the
 *   subtree rooted at `node` without extra state (`null -> 0`, node adds `1`),
 *   forming the template for Stage 2 structural recursion problems. Top-down
 *   passes `currentDepth` downward so `null` reflects the branch length above it.
 * - Why BFS time is O(n), not O(H): even though the outer loop runs `depth` (H)
 *   times, the inner loop still polls every node at each level, so every node
 *   is offered and polled once across the full run.
 * - DFS O(H) vs. BFS O(W) space: recursive DFS holds only one active
 *   root-to-leaf path on the call stack at a time (`O(H)`), whereas BFS holds
 *   an entire level in the queue (`O(W)`).
 *
 * Edge cases:
 * - Empty tree (`root == null`): returns `0` in all three variants (BFS skips
 *   enqueuing `null` and never enters the `while` loop).
 * - Single-node tree (`[1]`): returns `1`.
 * - Completely skewed tree (height = n, width = 1): stresses DFS stack to O(n)
 *   while BFS queue stays O(1).
 *
 * Complexity:
 * - Time: O(n) for all three approaches — every node is visited once.
 * - Auxiliary space:
 *   - Bottom-up & top-down recursive DFS: O(H) call-stack space
 *     (O(log n) balanced, O(n) skewed).
 *   - Iterative BFS: O(W) queue space where W is maximum tree width
 *     (O(n) on a complete tree where the bottom level has ~n/2 nodes,
 *     O(1) on a skewed tree).
 */
public class MaximumDepthOfBinaryTree {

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
     * Approach 1: Bottom-up recursive DFS (O(n) time, O(H) call-stack space).
     */
    public int maxDepth(TreeNode root) {
        if (root == null) {
            return 0;
        }
        int leftDepth = maxDepth(root.left);
        int rightDepth = maxDepth(root.right);
        return 1 + Math.max(leftDepth, rightDepth);
    }

    /**
     * Approach 2: Top-down recursive DFS (O(n) time, O(H) call-stack space).
     */
    public int maxDepthTopDown(TreeNode root) {
        return getMaxDepthRecursive(root, 0);
    }

    private int getMaxDepthRecursive(TreeNode node, int currentDepth) {
        if (node == null) {
            return currentDepth;
        }
        return Math.max(
                getMaxDepthRecursive(node.left, currentDepth + 1),
                getMaxDepthRecursive(node.right, currentDepth + 1));
    }

    /**
     * Approach 3: Iterative BFS using an ArrayDeque queue (O(n) time, O(W) space).
     */
    public int maxDepthBFS(TreeNode root) {
        int depth = 0;
        Queue<TreeNode> processingQueue = new ArrayDeque<>();
        if (root != null) {
            processingQueue.offer(root);
        }

        while (!processingQueue.isEmpty()) {
            // Snapshot current level width so newly offered children stay in the next level.
            int currentSize = processingQueue.size();
            depth++;
            for (int i = 0; i < currentSize; i++) {
                TreeNode nodePopped = processingQueue.poll();
                if (nodePopped.left != null) {
                    processingQueue.offer(nodePopped.left);
                }
                if (nodePopped.right != null) {
                    processingQueue.offer(nodePopped.right);
                }
            }
        }

        return depth;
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
            MaximumDepthOfBinaryTree sol, String name, Integer[] input, int expected) {
        TreeNode root = buildTree(input);
        int r1 = sol.maxDepth(root);
        int r2 = sol.maxDepthTopDown(root);
        int r3 = sol.maxDepthBFS(root);
        boolean ok = r1 == expected && r2 == expected && r3 == expected;
        System.out.println((ok ? "PASS" : "FAIL") + " | " + name
                + " | bottomUp=" + r1 + " topDown=" + r2 + " bfs=" + r3);
    }

    public static void main(String[] args) {
        MaximumDepthOfBinaryTree sol = new MaximumDepthOfBinaryTree();

        verifyCase(sol, "Empty tree", new Integer[] {}, 0);
        verifyCase(sol, "Single node", new Integer[] {1}, 1);
        verifyCase(sol, "LC Example 1", new Integer[] {3, 9, 20, null, null, 15, 7}, 3);
        verifyCase(sol, "LC Example 2 (skewed right)", new Integer[] {1, null, 2}, 2);
        verifyCase(sol, "Left-skewed chain", new Integer[] {1, 2, null, 3, null, 4}, 4);
    }
}
