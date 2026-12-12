import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Queue;

/**
 * LeetCode 226: Invert Binary Tree
 * https://leetcode.com/problems/invert-binary-tree/
 *
 * Problem:
 * Given the root of a binary tree, invert the tree (mirror it left-to-right at
 * every node) and return its root.
 *
 * Approach:
 * Three equivalent in-place implementations are included:
 * 1. Recursive DFS (`invertTree` / `invertTreeRecursive`): swap `node.left` and
 *    `node.right` first (preorder), then recurse on both children.
 * 2. Iterative BFS (`iterativeInvertTreeBFS`): enqueue `root` (if non-null)
 *    into an `ArrayDeque` queue and poll nodes level by level, swapping each
 *    polled node's children and enqueuing its non-null children.
 * 3. Iterative DFS (`iterativeInvertTreeDFS`): push `root` (if non-null) onto
 *    an `ArrayDeque` stack and pop nodes, swapping each node's children and
 *    pushing its non-null children.
 *
 * Key insight / invariant:
 * - Preorder (`swap -> left -> right`) and postorder (`left -> right -> swap`)
 *   recursion both invert every node exactly once.
 * - Inorder (`left -> swap -> right`) fails because after swapping, `node.right`
 *   holds the already-inverted original left subtree, so recursing right
 *   inverts it a second time and leaves the original right subtree untouched.
 * - Switching `Queue` (`offer`/`poll`) to `Deque` stack (`push`/`pop`) converts
 *   BFS directly into iterative DFS while preserving the exact same node-swap
 *   invariant.
 *
 * Edge cases:
 * - Empty tree (`root == null`): returns `null` without pushing `null` into
 *   `ArrayDeque`.
 * - Single-node tree and trees where only one child is present (a single child
 *   moves to the opposite side and `null` moves to the original side).
 *
 * Complexity:
 * - Time: O(n) for all three approaches — every node is visited and swapped once.
 * - Auxiliary space:
 *   - Recursive DFS & Iterative DFS: O(H) (O(log n) balanced, O(n) skewed).
 *   - Iterative BFS: O(W) where W is maximum width (up to O(n) on a complete tree).
 */
public class InvertBinaryTree {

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
     * Approach 1: Recursive preorder DFS (O(n) time, O(H) call-stack space).
     */
    public TreeNode invertTree(TreeNode root) {
        invertTreeRecursive(root);
        return root;
    }

    private void invertTreeRecursive(TreeNode node) {
        if (node == null) {
            return;
        }

        TreeNode temp = node.left;
        node.left = node.right;
        node.right = temp;

        invertTreeRecursive(node.left);
        invertTreeRecursive(node.right);
    }

    /**
     * Approach 2: Iterative BFS using an ArrayDeque queue (O(n) time, O(W) space).
     */
    public TreeNode iterativeInvertTreeBFS(TreeNode root) {
        Queue<TreeNode> queue = new ArrayDeque<>();
        if (root != null) {
            queue.offer(root);
        }

        while (!queue.isEmpty()) {
            int currentSize = queue.size();
            for (int i = 0; i < currentSize; i++) {
                TreeNode currentNodeProcessed = queue.poll();

                TreeNode temp = currentNodeProcessed.left;
                currentNodeProcessed.left = currentNodeProcessed.right;
                currentNodeProcessed.right = temp;

                if (currentNodeProcessed.left != null) {
                    queue.offer(currentNodeProcessed.left);
                }
                if (currentNodeProcessed.right != null) {
                    queue.offer(currentNodeProcessed.right);
                }
            }
        }

        return root;
    }

    /**
     * Approach 3: Iterative DFS using an ArrayDeque stack (O(n) time, O(H) space).
     */
    public TreeNode iterativeInvertTreeDFS(TreeNode root) {
        Deque<TreeNode> stack = new ArrayDeque<>();
        if (root != null) {
            stack.push(root);
        }

        while (!stack.isEmpty()) {
            TreeNode currentProcessingNode = stack.pop();

            TreeNode temp = currentProcessingNode.left;
            currentProcessingNode.left = currentProcessingNode.right;
            currentProcessingNode.right = temp;

            if (currentProcessingNode.right != null) {
                stack.push(currentProcessingNode.right);
            }
            if (currentProcessingNode.left != null) {
                stack.push(currentProcessingNode.left);
            }
        }

        return root;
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

    private static boolean sameTree(TreeNode a, TreeNode b) {
        if (a == null && b == null) {
            return true;
        }
        if (a == null || b == null || a.val != b.val) {
            return false;
        }
        return sameTree(a.left, b.left) && sameTree(a.right, b.right);
    }

    private static void verifyCase(
            InvertBinaryTree sol, String name, Integer[] input, Integer[] expectedVals) {
        TreeNode r1 = sol.invertTree(buildTree(input));
        TreeNode r2 = sol.iterativeInvertTreeBFS(buildTree(input));
        TreeNode r3 = sol.iterativeInvertTreeDFS(buildTree(input));
        TreeNode expected = buildTree(expectedVals);
        boolean ok = sameTree(r1, expected) && sameTree(r2, expected) && sameTree(r3, expected);
        System.out.println((ok ? "PASS" : "FAIL") + " | " + name);
    }

    public static void main(String[] args) {
        InvertBinaryTree sol = new InvertBinaryTree();

        verifyCase(sol, "Empty tree", new Integer[] {}, new Integer[] {});
        verifyCase(sol, "Single node", new Integer[] {1}, new Integer[] {1});
        verifyCase(
                sol,
                "LC Example 1",
                new Integer[] {4, 2, 7, 1, 3, 6, 9},
                new Integer[] {4, 7, 2, 9, 6, 3, 1});
        verifyCase(
                sol,
                "Asymmetric tree",
                new Integer[] {1, 2, null, 3},
                new Integer[] {1, null, 2, null, 3});
    }
}
