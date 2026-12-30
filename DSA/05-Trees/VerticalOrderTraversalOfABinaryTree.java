import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.TreeMap;

/**
 * LeetCode 987: Vertical Order Traversal of a Binary Tree
 * https://leetcode.com/problems/vertical-order-traversal-of-a-binary-tree/
 *
 * Problem:
 * Assign every node a coordinate `(row, col)` starting with `root` at `(0, 0)`:
 * - Left child  -> `(row + 1, col - 1)`
 * - Right child -> `(row + 1, col + 1)`
 * Return node values grouped by `col` from leftmost to rightmost. Within each
 * column, order by `row` top-to-bottom; nodes sharing the exact same `(row, col)`
 * must be sorted ascending by value.
 *
 * Approach:
 * Preorder DFS into nested `TreeMap<Integer, TreeMap<Integer, List<Integer>>>`:
 * 1. Outer `TreeMap` (`columnsMap`) is keyed by `col` (sorted left -> right).
 * 2. Inner `TreeMap` (`rowsMap`) is keyed by `row` (sorted top -> bottom).
 * 3. Bucket `List<Integer>` (`sameCoordValues`) stores all node values that
 *    land on the exact same `(row, col)` coordinate.
 * 4. Drain `columnsMap.values()` and `rowsMap.values()`, sorting only each
 *    `sameCoordValues` bucket before appending to `columnValues`.
 *
 * Key insight / invariant:
 * - Naming coordinates `col` and `row` (instead of `verticalLevel` /
 *   `horizontalLevel`) prevents axis mix-ups: moving left/right changes `col`
 *   by -1/+1, while moving down one depth always increments `row` by +1.
 * - Because DFS visits nodes in preorder rather than sorted value order, nodes
 *   sharing `(row, col)` must be sorted explicitly before emitting them.
 * - Only values at the *exact same* `(row, col)` are sorted together; values in
 *   different rows stay strictly ordered by `row`.
 *
 * Alternatives (same worst-case O(n log n) time):
 * - Use `PriorityQueue<Integer>` instead of `List<Integer>` per `(row, col)`
 *   bucket and `poll()` values out in ascending order.
 * - Collect flat `(col, row, val)` tuples via DFS/BFS, sort once by
 *   `(col, row, val)`, then group contiguous equal `col` entries (lower
 *   per-node map overhead, often faster in practice).
 *
 * Pitfalls & edge cases:
 * - Confusing DFS insertion order with value order at colliding `(row, col)`
 *   cells (e.g. `[1, 2, 3, 4, 6, 5, 7]` has `5` and `6` both at `(2, 0)`).
 * - Empty tree (`root == null`): returns `[]`.
 * - Single-node and skewed trees (all nodes in distinct columns).
 *
 * Complexity:
 * - Time: O(n log n) worst case — each of the n nodes does TreeMap lookups/
 *   inserts in O(log C + log R), and sorting all `(row, col)` buckets takes
 *   sum(k_i log k_i) <= O(n log n).
 * - Auxiliary space: O(n) for the nested maps storing all node values, plus
 *   O(H) DFS recursion stack (O(log n) balanced, O(n) skewed).
 */
public class VerticalOrderTraversalOfABinaryTree {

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
     * Groups nodes by (col, row) via nested TreeMaps and sorts only colliding
     * coordinates (O(n log n) time, O(n) auxiliary space).
     */
    public List<List<Integer>> verticalTraversal(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();
        // col -> (row -> node values at that exact coordinate)
        Map<Integer, TreeMap<Integer, List<Integer>>> columnsMap = new TreeMap<>();
        collectNodes(root, 0, 0, columnsMap);

        for (TreeMap<Integer, List<Integer>> rowsMap : columnsMap.values()) {
            List<Integer> columnValues = new ArrayList<>();
            for (List<Integer> sameCoordValues : rowsMap.values()) {
                // Break ties ascending only for nodes sharing the same (row, col).
                Collections.sort(sameCoordValues);
                columnValues.addAll(sameCoordValues);
            }
            result.add(columnValues);
        }

        return result;
    }

    private void collectNodes(
            TreeNode node,
            int col,
            int row,
            Map<Integer, TreeMap<Integer, List<Integer>>> columnsMap) {
        if (node == null) {
            return;
        }

        TreeMap<Integer, List<Integer>> rowsMap =
                columnsMap.getOrDefault(col, new TreeMap<>());
        List<Integer> sameCoordValues =
                rowsMap.getOrDefault(row, new ArrayList<>());
        sameCoordValues.add(node.val);
        rowsMap.put(row, sameCoordValues);
        columnsMap.put(col, rowsMap);

        collectNodes(node.left, col - 1, row + 1, columnsMap);
        collectNodes(node.right, col + 1, row + 1, columnsMap);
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
            VerticalOrderTraversalOfABinaryTree sol,
            String name,
            TreeNode root,
            List<List<Integer>> expected) {
        List<List<Integer>> actual = sol.verticalTraversal(root);
        boolean ok = actual.equals(expected);
        System.out.println((ok ? "PASS" : "FAIL") + " | " + name + " -> " + actual);
        if (!ok) {
            throw new AssertionError(name + " expected " + expected + " but got " + actual);
        }
    }

    public static void main(String[] args) {
        VerticalOrderTraversalOfABinaryTree sol = new VerticalOrderTraversalOfABinaryTree();

        verifyCase(sol, "Empty tree", buildTree(), Arrays.asList());
        verifyCase(sol, "Single node", buildTree(1), Arrays.asList(Arrays.asList(1)));
        verifyCase(
                sol,
                "LC Example 1",
                buildTree(3, 9, 20, null, null, 15, 7),
                Arrays.asList(
                        Arrays.asList(9),
                        Arrays.asList(3, 15),
                        Arrays.asList(20),
                        Arrays.asList(7)));
        verifyCase(
                sol,
                "LC Example 2 (tie 5, 6 at (2, 0))",
                buildTree(1, 2, 3, 4, 5, 6, 7),
                Arrays.asList(
                        Arrays.asList(4),
                        Arrays.asList(2),
                        Arrays.asList(1, 5, 6),
                        Arrays.asList(3),
                        Arrays.asList(7)));
        verifyCase(
                sol,
                "LC Example 3 (tie 6, 5 out of order)",
                buildTree(1, 2, 3, 4, 6, 5, 7),
                Arrays.asList(
                        Arrays.asList(4),
                        Arrays.asList(2),
                        Arrays.asList(1, 5, 6),
                        Arrays.asList(3),
                        Arrays.asList(7)));
    }
}
