import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.List;
import java.util.Queue;

/**
 * LeetCode 145: Binary Tree Postorder Traversal
 * https://leetcode.com/problems/binary-tree-postorder-traversal/
 *
 * Problem:
 * Given the root of a binary tree, return the postorder traversal of its nodes'
 * values (Left -> Right -> Root).
 *
 * Approach:
 * Four equivalent implementations are included:
 * 1. Recursive DFS (`postorderTraversal`): recurse on `node.left`, then
 *    `node.right`, and record `node.val` after both children finish.
 * 2. Iterative 2-stack DFS (`postorderTraversalIterativeTwoStack`): run a
 *    mirrored preorder (`Root -> Right -> Left`) on `processStack` by pushing
 *    `left` before `right` and pushing popped nodes onto `resultStack`; popping
 *    `resultStack` reverses the sequence to `Left -> Right -> Root`.
 * 3. Iterative 1-stack `temp` DFS (`postorderTraversalIterativeOneStack`):
 *    walk left pushing nodes onto `stack`. When `currentNode == null`, inspect
 *    `temp = stack.peek().right`: if `temp != null`, enter the right subtree;
 *    if `temp == null`, pop and record, then keep popping ancestors while the
 *    just-finished node equals `stack.peek().right`.
 * 4. Iterative 1-stack `prev` DFS (`postorderTraversalOneStackPrev`): cleaner
 *    1-stack alternative that tracks `prev` (the last popped/recorded node).
 *    When `curr == null`, peek `top = stack.peek()`: if `top.right == null` or
 *    `top.right == prev`, both subtrees are done so pop/record `top` and set
 *    `prev = top`; otherwise descend into `curr = top.right`.
 *
 * Key insight / invariant:
 * - In `ArrayDeque`, `push()`/`pop()` operate on the head (LIFO stack),
 *   whereas `add()` appends to the tail (FIFO queue). Both stacks in the
 *   2-stack approach must use `push()` and `pop()`.
 * - In 1-stack postorder, a node stays on the stack until BOTH its left and
 *   right subtrees complete; either an explicit `prev` pointer or climbing up
 *   `temp == stack.peek().right` distinguishes returning from left vs. right.
 *
 * Edge cases:
 * - Empty tree (`root == null`): returns an empty list (important before
 *   `processStack.push(root)`, since `ArrayDeque` rejects `null`).
 * - Single-node tree, left-skewed chain, and right-skewed chain (where the
 *   inner right-spine climb or `prev` checks pop all ancestors cleanly).
 *
 * Complexity:
 * - Time: O(n) for all four approaches — each node is pushed and popped once.
 * - Auxiliary space:
 *   - Recursive & 1-stack (`temp` / `prev`): O(H) (O(log n) balanced, O(n) skewed).
 *   - 2-stack: O(n) in all cases because `resultStack` stores all n nodes.
 */
public class BinaryTreePostorderTraversal {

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
     * Approach 1: Recursive DFS (O(n) time, O(H) call-stack space).
     */
    public List<Integer> postorderTraversal(TreeNode root) {
        List<Integer> postOrder = new ArrayList<>();
        postorderTraversalRecursive(root, postOrder);
        return postOrder;
    }

    private void postorderTraversalRecursive(TreeNode node, List<Integer> postOrder) {
        if (node == null) {
            return;
        }

        postorderTraversalRecursive(node.left, postOrder);
        postorderTraversalRecursive(node.right, postOrder);
        postOrder.add(node.val);
    }

    /**
     * Approach 2: Iterative 2-stack DFS (O(n) time, O(n) space).
     * Builds Root -> Right -> Left and reverses it by popping `resultStack`.
     */
    public List<Integer> postorderTraversalIterativeTwoStack(TreeNode root) {
        List<Integer> postOrder = new ArrayList<>();
        if (root == null) {
            return postOrder;
        }

        Deque<TreeNode> processStack = new ArrayDeque<>();
        Deque<TreeNode> resultStack = new ArrayDeque<>();
        processStack.push(root);

        while (!processStack.isEmpty()) {
            TreeNode currentNode = processStack.pop();
            // Push left before right so right pops first -> Root -> Right -> Left on resultStack.
            if (currentNode.left != null) {
                processStack.push(currentNode.left);
            }
            if (currentNode.right != null) {
                processStack.push(currentNode.right);
            }
            // Must use push() (not add()) so popping resultStack reverses the sequence.
            resultStack.push(currentNode);
        }

        while (!resultStack.isEmpty()) {
            TreeNode currentNode = resultStack.pop();
            postOrder.add(currentNode.val);
        }

        return postOrder;
    }

    /**
     * Approach 3: Iterative 1-stack DFS using `temp` right-spine climbing
     * (O(n) time, O(H) space).
     */
    public List<Integer> postorderTraversalIterativeOneStack(TreeNode root) {
        List<Integer> postOrder = new ArrayList<>();
        if (root == null) {
            return postOrder;
        }

        Deque<TreeNode> stack = new ArrayDeque<>();
        TreeNode currentNode = root;

        while (currentNode != null || !stack.isEmpty()) {
            if (currentNode != null) {
                stack.push(currentNode);
                currentNode = currentNode.left;
            } else {
                TreeNode temp = stack.peek().right;
                if (temp == null) {
                    temp = stack.pop();
                    postOrder.add(temp.val);
                    // Climb back up any ancestors whose right child we just finished.
                    while (!stack.isEmpty() && temp == stack.peek().right) {
                        temp = stack.pop();
                        postOrder.add(temp.val);
                    }
                } else {
                    currentNode = temp;
                }
            }
        }

        return postOrder;
    }

    /**
     * Approach 4: Cleaner 1-stack alternative to `postorderTraversalIterativeOneStack`
     * (O(n) time, O(H) space). Avoids the nested right-spine `while` loop by tracking
     * `prev` (the most recently visited node) to detect when `top.right` is done.
     */
    public List<Integer> postorderTraversalOneStackPrev(TreeNode root) {
        List<Integer> postOrder = new ArrayList<>();
        Deque<TreeNode> stack = new ArrayDeque<>();
        TreeNode curr = root;
        TreeNode prev = null;

        while (curr != null || !stack.isEmpty()) {
            if (curr != null) {
                stack.push(curr);
                curr = curr.left;
            } else {
                TreeNode top = stack.peek();
                // Visit top once it has no right child or we just returned from top.right.
                if (top.right == null || top.right == prev) {
                    stack.pop();
                    postOrder.add(top.val);
                    prev = top;
                } else {
                    curr = top.right;
                }
            }
        }

        return postOrder;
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
            BinaryTreePostorderTraversal sol, String name, TreeNode root, List<Integer> expected) {
        List<Integer> rec = sol.postorderTraversal(root);
        List<Integer> twoStack = sol.postorderTraversalIterativeTwoStack(root);
        List<Integer> oneStackTemp = sol.postorderTraversalIterativeOneStack(root);
        List<Integer> oneStackPrev = sol.postorderTraversalOneStackPrev(root);
        boolean ok =
                rec.equals(expected)
                        && twoStack.equals(expected)
                        && oneStackTemp.equals(expected)
                        && oneStackPrev.equals(expected);
        System.out.println(
                (ok ? "PASS" : "FAIL")
                        + " | "
                        + name
                        + " -> rec="
                        + rec
                        + ", 2stack="
                        + twoStack
                        + ", 1stackTemp="
                        + oneStackTemp
                        + ", 1stackPrev="
                        + oneStackPrev);
    }

    public static void main(String[] args) {
        BinaryTreePostorderTraversal sol = new BinaryTreePostorderTraversal();

        verifyCase(sol, "Empty tree", buildTree(), Arrays.asList());
        verifyCase(sol, "Single node", buildTree(1), Arrays.asList(1));
        verifyCase(sol, "LC Example 1", buildTree(1, null, 2, 3), Arrays.asList(3, 2, 1));
        verifyCase(sol, "5-node tree", buildTree(1, 2, 3, 4, 5), Arrays.asList(4, 5, 2, 3, 1));
        verifyCase(sol, "Left-skewed", buildTree(3, 2, null, 1), Arrays.asList(1, 2, 3));
        verifyCase(sol, "Right-skewed", buildTree(1, null, 2, null, 3), Arrays.asList(3, 2, 1));
    }
}
