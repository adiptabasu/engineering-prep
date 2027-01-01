import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;

/**
 * GeeksforGeeks: Bottom View of Binary Tree (Striver L23)
 * https://practice.geeksforgeeks.org/problems/bottom-view-of-binary-tree/1
 *
 * Note: GeeksforGeeks uses `ArrayList<Integer>` return type and `Node` with
 * `node.data`; this local reference file uses `TreeNode` with `node.val` to
 * match the rest of `05-Trees`.
 *
 * Problem:
 * Given the root of a binary tree, return the nodes visible when viewing the
 * tree straight up from below, ordered from leftmost column (`col`) to
 * rightmost column. Start `root` at `col = 0`; left child -> `col - 1`,
 * right child -> `col + 1`. If multiple nodes share the same bottommost depth
 * and column, the later (rightmost) node in level order wins.
 *
 * Approach (Optimal BFS + HashMap + [minCol, maxCol] sweep):
 * 1. Perform level-order BFS storing `(node, col)` pairs in an `ArrayDeque`.
 * 2. Track `minColumnValue` and `maxColumnValue` (initialized to `MAX_VALUE` /
 *    `MIN_VALUE`) as nodes are polled.
 * 3. Use `bottomViewMap.put(col, node.val)` (overwriting earlier entries,
 *    unlike Top View's `putIfAbsent`) so the deepest—and on ties, rightmost—
 *    node at each column remains.
 * 4. Sweep `i` from `minColumnValue` to `maxColumnValue` to emit values
 *    left-to-right in expected O(n) time without a `TreeMap`.
 *
 * Key insight / invariant:
 * - BFS processes nodes in strictly non-decreasing depth (`row`) and left-to-
 *   right within each level. Overwriting `bottomViewMap.put(col, node.val)`
 *   guarantees the last node written for `col` is the deepest (and rightmost
 *   on same-depth ties).
 * - Adjacent columns step by ±1 from `0`, so every integer in
 *   `[minColumnValue, maxColumnValue]` exists in `bottomViewMap`.
 * - Initializing `min = Integer.MAX_VALUE` and `max = Integer.MIN_VALUE` handles
 *   `root == null` naturally because `min <= max` is false (0 loop iterations).
 *
 * Pitfalls & edge cases:
 * - Using `if (!queue.isEmpty())` instead of `while (!queue.isEmpty())` pops
 *   only `root` and drops the rest of the tree.
 * - Using `putIfAbsent` instead of `put` gives Top View instead of Bottom View.
 * - Empty tree (`root == null`): returns `[]`.
 * - Same `(row, col)` tie (e.g. `[1, 2, 3, 4, 5, 6, 7]` has `5` and `6` at
 *   `(2, 0)`): `6` overwrites `5` so `6` appears in the output.
 * - Deep overhang (left subtree bends right into positive columns below any
 *   right-subtree node): BFS depth ordering keeps the deeper node.
 *
 * Complexity:
 * - Time: O(n) expected — every node is enqueued, polled, and inserted into
 *   the `HashMap` once in O(1) expected time, followed by an O(C) sweep
 *   (`C <= n`).
 * - Auxiliary space: O(W + C) = O(n) worst case (W for BFS queue, C for map).
 */
public class BottomViewOfBinaryTree {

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

    public static class Pair {
        int columnValue;
        TreeNode node;

        public Pair(TreeNode node, int columnValue) {
            this.node = node;
            this.columnValue = columnValue;
        }
    }

    /**
     * Level-order BFS overwriting the latest node seen per column, then
     * sweeping [minColumnValue, maxColumnValue] (O(n) expected time,
     * O(W + C) auxiliary space).
     */
    public List<Integer> bottomView(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        Map<Integer, Integer> bottomViewMap = new HashMap<>();
        Queue<Pair> processingElementsQueue = new ArrayDeque<>();
        int maxColumnValue = Integer.MIN_VALUE;
        int minColumnValue = Integer.MAX_VALUE;

        if (root != null) {
            processingElementsQueue.offer(new Pair(root, 0));
        }

        while (!processingElementsQueue.isEmpty()) {
            Pair processingElement = processingElementsQueue.poll();
            maxColumnValue = Math.max(maxColumnValue, processingElement.columnValue);
            minColumnValue = Math.min(minColumnValue, processingElement.columnValue);

            // Overwrite so deepest (and rightmost on same-depth ties) wins.
            bottomViewMap.put(processingElement.columnValue, processingElement.node.val);

            if (processingElement.node.left != null) {
                processingElementsQueue.offer(
                        new Pair(processingElement.node.left, processingElement.columnValue - 1));
            }
            if (processingElement.node.right != null) {
                processingElementsQueue.offer(
                        new Pair(processingElement.node.right, processingElement.columnValue + 1));
            }
        }

        // Columns change by ±1 from 0, so every integer in [min, max] exists.
        // For root == null, MAX_VALUE <= MIN_VALUE is false so this runs 0 times.
        for (int i = minColumnValue; i <= maxColumnValue; i++) {
            result.add(bottomViewMap.get(i));
        }

        return result;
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
            BottomViewOfBinaryTree sol,
            String name,
            TreeNode root,
            List<Integer> expected) {
        List<Integer> actual = sol.bottomView(root);
        boolean ok = actual.equals(expected);
        System.out.println((ok ? "PASS" : "FAIL") + " | " + name + " -> " + actual);
        if (!ok) {
            throw new AssertionError(name + " expected " + expected + " but got " + actual);
        }
    }

    public static void main(String[] args) {
        BottomViewOfBinaryTree sol = new BottomViewOfBinaryTree();

        verifyCase(sol, "Empty tree", buildTree(), Arrays.asList());
        verifyCase(sol, "Single node", buildTree(1), Arrays.asList(1));
        verifyCase(
                sol,
                "Complete 3-level (tie 5, 6 at (2, 0) -> 6 wins)",
                buildTree(1, 2, 3, 4, 5, 6, 7),
                Arrays.asList(4, 2, 6, 3, 7));
        verifyCase(
                sol,
                "Deep left overhang into +col",
                buildTree(1, 2, 3, null, 4, null, null, null, 5),
                Arrays.asList(2, 4, 5));
        verifyCase(
                sol,
                "Left-only skewed",
                buildTree(1, 2, null, 3),
                Arrays.asList(3, 2, 1));
    }
}
