import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.List;
import java.util.Queue;

/**
 * LeetCode 103: Binary Tree Zigzag Level Order Traversal
 * https://leetcode.com/problems/binary-tree-zigzag-level-order-traversal/
 *
 * Problem:
 * Given the root of a binary tree, return the zigzag level order traversal of
 * its nodes' values (level 0 left-to-right, level 1 right-to-left, alternating
 * every level).
 *
 * Approach:
 * Single-deque Breadth-First Search (BFS) using explicit `First`/`Last` ends:
 * 1. Guard `if (root != null)` before adding `root` with `addLast(root)`.
 * 2. Track direction with `boolean reverse = false`, snapshotting
 *    `currentSize = processingDeque.size()` at the start of every level.
 * 3. When `reverse == false` (left-to-right):
 *    - Remove current-level nodes from the front (`removeFirst()`).
 *    - Append next-level children to the back (`addLast`): `left`, then `right`.
 * 4. When `reverse == true` (right-to-left):
 *    - Remove current-level nodes from the back (`removeLast()`).
 *    - Prepend next-level children to the front (`addFirst`): `right`, then `left`.
 * 5. Append the level list to `result` and flip `reverse = !reverse`.
 *
 * Key insight / invariant:
 * - At the start of every level, `processingDeque` stores the entire current
 *   level in strict left-to-right order (front = leftmost, back = rightmost).
 * - Always reading from one end and writing next-level children to the opposite
 *   end keeps current-level nodes completely separated from next-level nodes.
 * - On `reverse == true`, nodes are popped right-to-left from the back, so
 *   calling `addFirst(right)` before `addFirst(left)` places each node's `left`
 *   child ahead of its `right` child at the front, restoring the left-to-right
 *   order for the following level.
 *
 * Alternative:
 * - Standard FIFO BFS writing `node.val` into a pre-sized level array at index
 *   `i` (when left-to-right) or `currentSize - 1 - i` (when right-to-left), or
 *   reversing the level list on odd levels. Same O(n) time and O(W) space.
 *
 * Pitfalls & edge cases:
 * - Mixing `ArrayDeque` aliases (`push`/`pop`/`poll` all touch the front, while
 *   `offer` touches the back) reads and writes the same end, mixing levels and
 *   scrambling order. Prefer explicit `addFirst`/`removeFirst`/`addLast`/`removeLast`.
 * - Forgetting to check `root != null` before inserting into `ArrayDeque`
 *   throws `NullPointerException`.
 * - Empty tree (`root == null`): returns `[]`.
 * - Single-node, complete, skewed, and 4+ level trees (where mixing front
 *   writes with front reads immediately pulls level-3 nodes into level 2).
 *
 * Complexity:
 * - Time: O(n) — each node is added to and removed from the deque once in O(1).
 * - Auxiliary space: O(W) where W is the maximum width of the tree (up to
 *   ~n/2 = O(n) on a complete tree's bottom level, vs O(1) on a skewed tree),
 *   excluding the O(n) output list.
 */
public class BinaryTreeZigzagLevelOrderTraversal {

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
     * Alternating-direction BFS with a single deque preserving left-to-right
     * order from front to back at the start of every level (O(n) time, O(W) space).
     */
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();

        Deque<TreeNode> processingDeque = new ArrayDeque<>();
        if (root != null) {
            processingDeque.addLast(root);
        }

        boolean reverse = false;
        while (!processingDeque.isEmpty()) {
            // Snapshot only this level so writes to the opposite end never mix in.
            int currentSize = processingDeque.size();
            List<Integer> levelNodeValueData = new ArrayList<>();

            for (int i = 0; i < currentSize; i++) {
                if (reverse) {
                    TreeNode currentNode = processingDeque.removeLast();
                    // Prepend right then left so front-to-back stays left-to-right.
                    if (currentNode.right != null) {
                        processingDeque.addFirst(currentNode.right);
                    }
                    if (currentNode.left != null) {
                        processingDeque.addFirst(currentNode.left);
                    }
                    levelNodeValueData.add(currentNode.val);
                } else {
                    TreeNode currentNode = processingDeque.removeFirst();
                    if (currentNode.left != null) {
                        processingDeque.addLast(currentNode.left);
                    }
                    if (currentNode.right != null) {
                        processingDeque.addLast(currentNode.right);
                    }
                    levelNodeValueData.add(currentNode.val);
                }
            }
            result.add(levelNodeValueData);
            reverse = !reverse;
        }

        return result;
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
            BinaryTreeZigzagLevelOrderTraversal sol,
            String name,
            TreeNode root,
            List<List<Integer>> expected) {
        List<List<Integer>> actual = sol.zigzagLevelOrder(root);
        boolean ok = actual.equals(expected);
        System.out.println((ok ? "PASS" : "FAIL") + " | " + name + " -> " + actual);
        if (!ok) {
            throw new AssertionError(name + " expected " + expected + " but got " + actual);
        }
    }

    public static void main(String[] args) {
        BinaryTreeZigzagLevelOrderTraversal sol = new BinaryTreeZigzagLevelOrderTraversal();

        verifyCase(sol, "Empty tree", buildTree(), Arrays.asList());
        verifyCase(sol, "Single node", buildTree(1), Arrays.asList(Arrays.asList(1)));
        verifyCase(
                sol,
                "LC Example 1",
                buildTree(3, 9, 20, null, null, 15, 7),
                Arrays.asList(
                        Arrays.asList(3),
                        Arrays.asList(20, 9),
                        Arrays.asList(15, 7)));
        verifyCase(
                sol,
                "4-level complete tree",
                buildTree(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15),
                Arrays.asList(
                        Arrays.asList(1),
                        Arrays.asList(3, 2),
                        Arrays.asList(4, 5, 6, 7),
                        Arrays.asList(15, 14, 13, 12, 11, 10, 9, 8)));
        verifyCase(
                sol,
                "Left-skewed",
                buildTree(1, 2, null, 3),
                Arrays.asList(
                        Arrays.asList(1),
                        Arrays.asList(2),
                        Arrays.asList(3)));
    }
}
