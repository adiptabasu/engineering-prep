import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.TreeMap;

/**
 * GeeksforGeeks: Top View of Binary Tree (Striver L22)
 * https://practice.geeksforgeeks.org/problems/top-view-of-binary-tree/1
 *
 * Note: GeeksforGeeks uses `ArrayList<Integer>` return type and `Node` with
 * `node.data`; this local reference file uses `TreeNode` with `node.val` to
 * match the rest of `05-Trees`.
 *
 * Problem:
 * Given the root of a binary tree, return the nodes visible when viewing the
 * tree straight down from above, ordered from leftmost column (`col`) to
 * rightmost column. Start `root` at `col = 0`; left child -> `col - 1`,
 * right child -> `col + 1`.
 *
 * Approach (Main — learner's BFS + TreeMap):
 * 1. Perform level-order BFS storing `(node, col)` pairs in an `ArrayDeque`.
 * 2. Use `topViewMap.putIfAbsent(col, node.val)` so only the first (highest)
 *    node visited at each column is kept.
 * 3. Store entries in a `TreeMap<Integer, Integer>` so `entrySet()` emits
 *    values strictly from leftmost `col` to rightmost `col`.
 *
 * Key insight / invariant:
 * - BFS visits nodes in strictly non-decreasing depth (`row`). Therefore the
 *   very first node encountered at any column `col` is guaranteed to be the
 *   highest node visible from the top (and pushing `left` before `right` breaks
 *   same-`(row, col)` ties left-first).
 * - Plain DFS without tracking `row` breaks here because a deep node in the
 *   left subtree can reach a positive column *before* a shallower node in the
 *   right subtree is visited.
 *
 * Optimal variant (`topViewOptimal` below):
 * - Replace `TreeMap` with `HashMap` and track `minCol` / `maxCol` during BFS.
 * - Because adjacent columns differ by exactly ±1 starting from `0`, every
 *   integer column in `[minCol, maxCol]` exists in the map (once `root != null`).
 * - Looping `col = minCol .. maxCol` drops the per-node `log C` factor to
 *   expected O(n) time.
 *
 * Pitfalls & edge cases:
 * - Using `HashMap` and iterating `entrySet()` directly scrambles column order
 *   (hash buckets are not sorted by key).
 * - Forgetting `if (root == null) return result;` before looping
 *   `minCol .. maxCol` in the `HashMap` variant would insert `null` for `col = 0`.
 * - Deep overhang (e.g. left subtree bends right into `col = +1, +2` with no
 *   shallower node on the right): BFS + `putIfAbsent` handles it naturally.
 *
 * Complexity:
 * - Main (`TreeMap`):
 *   - Time: O(n log C) <= O(n log n), where C is the number of distinct columns.
 *   - Auxiliary space: O(W + C) = O(n) worst case (W for BFS queue, C for map).
 * - Optimal (`HashMap` + `minCol`/`maxCol`):
 *   - Time: O(n) expected.
 *   - Auxiliary space: O(W + C) = O(n) worst case.
 */
public class TopViewOfBinaryTree {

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

    // -------------------------------------------------------------------------
    // Main approach (learner's solution): BFS + TreeMap + putIfAbsent
    // -------------------------------------------------------------------------

    /**
     * Level-order BFS storing the first node seen per column in a TreeMap
     * (O(n log C) time, O(W + C) auxiliary space).
     */
    public List<Integer> topView(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        Map<Integer, Integer> topViewMap = new TreeMap<>();
        Queue<Pair> processingElementsQueue = new ArrayDeque<>();

        if (root != null) {
            processingElementsQueue.offer(new Pair(root, 0));
        }

        while (!processingElementsQueue.isEmpty()) {
            Pair processingElement = processingElementsQueue.poll();
            // BFS guarantees the first visit to any column is its highest node.
            topViewMap.putIfAbsent(processingElement.columnValue, processingElement.node.val);

            if (processingElement.node.left != null) {
                processingElementsQueue.offer(
                        new Pair(processingElement.node.left, processingElement.columnValue - 1));
            }
            if (processingElement.node.right != null) {
                processingElementsQueue.offer(
                        new Pair(processingElement.node.right, processingElement.columnValue + 1));
            }
        }

        for (Map.Entry<Integer, Integer> data : topViewMap.entrySet()) {
            result.add(data.getValue());
        }

        return result;
    }

    // -------------------------------------------------------------------------
    // Optimal O(n) reference: BFS + HashMap + [minCol, maxCol] contiguous sweep
    // -------------------------------------------------------------------------

    /**
     * Same BFS + putIfAbsent invariant, avoiding TreeMap's O(log C) overhead by
     * sweeping contiguous columns [minCol, maxCol] in expected O(n) time.
     */
    public List<Integer> topViewOptimal(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        if (root == null) {
            return result;
        }

        Map<Integer, Integer> topViewMap = new HashMap<>();
        Queue<Pair> queue = new ArrayDeque<>();
        queue.offer(new Pair(root, 0));
        int minCol = 0;
        int maxCol = 0;

        while (!queue.isEmpty()) {
            Pair curr = queue.poll();
            int col = curr.columnValue;
            topViewMap.putIfAbsent(col, curr.node.val);
            minCol = Math.min(minCol, col);
            maxCol = Math.max(maxCol, col);

            if (curr.node.left != null) {
                queue.offer(new Pair(curr.node.left, col - 1));
            }
            if (curr.node.right != null) {
                queue.offer(new Pair(curr.node.right, col + 1));
            }
        }

        // Columns change by ±1 from 0, so every integer in [minCol, maxCol] exists.
        for (int col = minCol; col <= maxCol; col++) {
            result.add(topViewMap.get(col));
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
            TopViewOfBinaryTree sol,
            String name,
            TreeNode root,
            List<Integer> expected) {
        List<Integer> treeMapRes = sol.topView(root);
        List<Integer> hashMapRes = sol.topViewOptimal(root);
        boolean ok = treeMapRes.equals(expected) && hashMapRes.equals(expected);
        System.out.println((ok ? "PASS" : "FAIL") + " | " + name + " -> " + treeMapRes);
        if (!ok) {
            throw new AssertionError(name
                    + " expected=" + expected
                    + " treeMap=" + treeMapRes
                    + " hashMap=" + hashMapRes);
        }
    }

    public static void main(String[] args) {
        TopViewOfBinaryTree sol = new TopViewOfBinaryTree();

        verifyCase(sol, "Empty tree", buildTree(), Arrays.asList());
        verifyCase(sol, "Single node", buildTree(1), Arrays.asList(1));
        verifyCase(
                sol,
                "Complete 3-level",
                buildTree(1, 2, 3, 4, 5, 6, 7),
                Arrays.asList(4, 2, 1, 3, 7));
        verifyCase(
                sol,
                "Deep left overhang into +col",
                buildTree(1, 2, null, null, 4, null, 5, null, 6),
                Arrays.asList(2, 1, 5, 6));
        verifyCase(
                sol,
                "Left-only skewed",
                buildTree(1, 2, null, 3),
                Arrays.asList(3, 2, 1));
    }
}
