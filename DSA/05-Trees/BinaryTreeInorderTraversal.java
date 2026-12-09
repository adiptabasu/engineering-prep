import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.List;
import java.util.Queue;

/**
 * LeetCode 94: Binary Tree Inorder Traversal
 * https://leetcode.com/problems/binary-tree-inorder-traversal/
 *
 * Problem:
 * Given the root of a binary tree, return the inorder traversal of its nodes'
 * values (Left -> Root -> Right).
 *
 * Approach:
 * Two equivalent implementations are included:
 * 1. Recursive DFS (`inorderTraversal`): pass a shared result list down a
 *    helper method, recursing on `node.left`, recording `node.val`, and then
 *    recursing on `node.right`.
 * 2. Iterative 1-stack DFS (`inorderTraversalIterative`): keep a cursor `node`
 *    and an explicit `ArrayDeque` stack. While `node != null`, push `node` and
 *    advance `node = node.left`. When `node == null`, break if the stack is
 *    empty; otherwise pop the waiting parent, record `node.val`, and shift the
 *    cursor to `node = node.right`.
 *
 * Key insight / invariant:
 * - Every node sitting on `stack` has not yet been recorded because we are
 *   still exploring its left subtree.
 * - Popping happens only after the left subtree finishes (`node == null`), at
 *   which point recording `node.val` and moving `node = node.right` preserves
 *   `Left -> Root -> Right`.
 * - Do NOT push `node.right` directly onto the stack in the `else` branch:
 *   `ArrayDeque` rejects `null`, and leaving `node` pointing to the popped node
 *   or also advancing `node = node.right` causes infinite loops or duplicates.
 *
 * Edge cases:
 * - Empty tree (`root == null`): `node == null` and `stack.isEmpty()` breaks
 *   immediately, returning an empty list.
 * - Single-node tree or nodes without right children (`node.right == null`).
 * - Skewed trees (left-skewed or right-skewed of height `n`): explicit stack
 *   avoids `StackOverflowError` on deep call stacks.
 *
 * Complexity:
 * - Time: O(n) for both approaches — every node is pushed and popped once.
 * - Auxiliary space: O(H) where H is tree height (O(log n) balanced, O(n)
 *   worst-case left-skewed), excluding the O(n) output list.
 */
public class BinaryTreeInorderTraversal {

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

    public List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> inorderValues = new ArrayList<>();
        inorderTraversalRecursive(root, inorderValues);
        return inorderValues;
    }

    private void inorderTraversalRecursive(TreeNode node, List<Integer> inorderValues) {
        if (node == null) {
            return;
        }

        inorderTraversalRecursive(node.left, inorderValues);
        inorderValues.add(node.val);
        inorderTraversalRecursive(node.right, inorderValues);
    }

    public List<Integer> inorderTraversalIterative(TreeNode root) {
        List<Integer> inorderValues = new ArrayList<>();
        Deque<TreeNode> stack = new ArrayDeque<>();
        TreeNode node = root;

        while (true) {
            if (node != null) {
                // Defer visiting `node` until its entire left subtree completes.
                stack.push(node);
                node = node.left;
            } else {
                if (stack.isEmpty()) {
                    break;
                }
                node = stack.pop();
                inorderValues.add(node.val);
                // Hand off `node.right` to the top `if (node != null)` check rather than pushing here.
                node = node.right;
            }
        }

        return inorderValues;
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
            BinaryTreeInorderTraversal sol, String name, TreeNode root, List<Integer> expected) {
        List<Integer> rec = sol.inorderTraversal(root);
        List<Integer> iter = sol.inorderTraversalIterative(root);
        boolean ok = rec.equals(expected) && iter.equals(expected);
        System.out.println(
                (ok ? "PASS" : "FAIL")
                        + " | "
                        + name
                        + " -> rec="
                        + rec
                        + ", iter="
                        + iter
                        + ", expected="
                        + expected);
    }

    public static void main(String[] args) {
        BinaryTreeInorderTraversal sol = new BinaryTreeInorderTraversal();

        verifyCase(sol, "Empty tree", buildTree(), Arrays.asList());
        verifyCase(sol, "Single node", buildTree(1), Arrays.asList(1));
        verifyCase(sol, "LC Example 1", buildTree(1, null, 2, 3), Arrays.asList(1, 3, 2));
        verifyCase(sol, "5-node tree", buildTree(1, 2, 3, 4, 5), Arrays.asList(4, 2, 5, 1, 3));
        verifyCase(sol, "Left-skewed", buildTree(3, 2, null, 1), Arrays.asList(1, 2, 3));
        verifyCase(sol, "Right-skewed", buildTree(1, null, 2, null, 3), Arrays.asList(1, 2, 3));
    }
}
