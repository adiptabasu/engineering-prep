import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

/**
 * LeetCode 144: Binary Tree Preorder Traversal
 * https://leetcode.com/problems/binary-tree-preorder-traversal/
 *
 * Problem:
 * Given the root of a binary tree, return the preorder traversal of its nodes'
 * values (Root -> Left -> Right).
 *
 * Approach:
 * Two equivalent implementations are included:
 * 1. Recursive DFS (`preorderTraversal`): pass a shared result list down a
 *    helper method, recording `node.val` before recursing on `node.left` and
 *    then `node.right`.
 * 2. Iterative 1-stack DFS (`preorderTraversalIterative`): push `root` onto an
 *    explicit `ArrayDeque` stack; while non-empty, pop `currentRoot`, record
 *    `currentRoot.val`, and push `currentRoot.right` before `currentRoot.left`.
 *
 * Key insight / invariant:
 * - Preorder processes each subtree root before either child subtree.
 * - Because an explicit stack is LIFO (Last-In, First-Out), pushing the right
 *   child before the left child guarantees the left child sits on top and is
 *   popped and processed first.
 * - Passing one `List<Integer>` down recursive calls avoids allocating and
 *   concatenating new lists at every subtree.
 *
 * Edge cases:
 * - Empty tree (`root == null`): returns an empty list immediately.
 * - Single-node tree or missing left/right children (`null` children are skipped).
 * - Deeply skewed trees (height `n`): recursion risks `StackOverflowError`, while
 *   the heap-allocated `ArrayDeque` avoids blowing the JVM call stack.
 *
 * Complexity:
 * - Time: O(n) for both approaches — every node is visited once.
 * - Auxiliary space: O(H) where H is tree height (O(log n) balanced, O(n)
 *   worst-case skewed), excluding the O(n) output list.
 */
public class BinaryTreePreorderTraversal {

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

    public List<Integer> preorderTraversal(TreeNode root) {
        List<Integer> values = new ArrayList<>();
        preorderTraversal(root, values);
        return values;
    }

    private void preorderTraversal(TreeNode node, List<Integer> values) {
        if (node == null) {
            return;
        }

        values.add(node.val);
        preorderTraversal(node.left, values);
        preorderTraversal(node.right, values);
    }

    public List<Integer> preorderTraversalIterative(TreeNode root) {
        List<Integer> preOrder = new ArrayList<>();
        if (root == null) {
            return preOrder;
        }

        Deque<TreeNode> stack = new ArrayDeque<>();
        stack.push(root);

        while (!stack.isEmpty()) {
            TreeNode currentRoot = stack.pop();
            preOrder.add(currentRoot.val);
            // Push right before left so LIFO pops left first.
            if (currentRoot.right != null) {
                stack.push(currentRoot.right);
            }
            if (currentRoot.left != null) {
                stack.push(currentRoot.left);
            }
        }

        return preOrder;
    }
}
