import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Deque;
import java.util.List;
import java.util.Queue;

/**
 * GeeksforGeeks: Boundary Traversal of binary tree (Striver L20)
 * https://practice.geeksforgeeks.org/problems/boundary-traversal-of-binary-tree/1
 *
 * Note: GeeksforGeeks uses `Node` with `node.data`; this local reference file
 * uses `TreeNode` with `node.val` to match the rest of `05-Trees`.
 *
 * Problem:
 * Return the anti-clockwise boundary traversal of a binary tree starting at
 * `root`, with no duplicate nodes:
 * 1. Root (if non-null and not a leaf; if it is a leaf, it appears once in step 3).
 * 2. Left boundary (top-down, excluding leaves).
 * 3. All leaf nodes (left-to-right).
 * 4. Right boundary (bottom-up / reversed, excluding leaves).
 *
 * Approach (Main — 3-part decomposition):
 * 1. Guard `root == null` (return `[]`). If `root` is not a leaf, add `root.val`.
 * 2. Walk the left boundary starting at `root.left`: while non-null and not a
 *    leaf, record `val` and move `left` if present, otherwise `right`.
 * 3. Collect all leaves left-to-right via iterative preorder DFS (push `right`
 *    before `left` on an `ArrayDeque` stack).
 * 4. Walk the right boundary starting at `root.right`: while non-null and not a
 *    leaf, record `val` and move `right` if present, otherwise `left`. Reverse
 *    that list with `Collections.reverse` (Java 8+ safe, unlike `List.reversed()`).
 *
 * Key insight / invariant:
 * - The fallback to the opposite child is valid only *inside* the left or right
 *   subtree, never starting at `root`. Starting both helpers at `root` both
 *   duplicates `root` and walks the same single-child branch on skewed trees.
 * - Handling a non-leaf `root` once up front while letting the leaf pass collect
 *   a single-node `root` guarantees every boundary node appears exactly once.
 *
 * Pitfalls & edge cases:
 * - Empty tree (`root == null`): returns `[]` without dereferencing `root.right`.
 * - Single-node tree (`[1]`): must return `[1]`, not `[1, 1]`.
 * - Left-only skewed tree (`1 -> 2 -> 3`): `[1, 2, 3]`.
 * - Right-only skewed tree (`1 -> 2 -> 3`): `[1, 3, 2]`.
 * - Zigzag inner boundaries (e.g. `2` has only right child `4`, `3` has only
 *   left child `5`): fallback finds `4` on the left boundary and `5` on the
 *   right boundary without losing nodes.
 * - `List.reversed()` requires Java 21+; prefer `Collections.reverse(...)`.
 *
 * Complexity (all three methods below):
 * - Time: O(n) — left boundary O(H) + leaf traversal O(n) + right boundary O(H)
 *   (or single DFS pass visiting each node once).
 * - Auxiliary space: O(H) for the DFS stack / recursion stack and temp right
 *   boundary list (O(log n) balanced, O(n) skewed), excluding the O(n) output.
 */
public class BoundaryTraversalOfBinaryTree {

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

    // -------------------------------------------------------------------------
    // Main approach (learner's solution): 3-pass decomposition with helper lists
    // -------------------------------------------------------------------------

    /**
     * Computes anti-clockwise boundary traversal by collecting the non-leaf root,
     * left boundary, leaves (iterative preorder DFS), and reversed right boundary.
     *
     * Time: O(n), Auxiliary space: O(H) excluding the O(n) output list.
     */
    public ArrayList<Integer> boundaryTraversal(TreeNode root) {
        ArrayList<Integer> boundaryElements = new ArrayList<>();
        if (root == null) {
            return boundaryElements;
        } else if (root.left != null || root.right != null) {
            // Single-node trees fall through to getLeafNodes so root is added once.
            boundaryElements.add(root.val);
        }

        List<Integer> leftBoundary = getLeftBoundaryElements(root.left);
        for (int value : leftBoundary) {
            boundaryElements.add(value);
        }

        List<Integer> leafNodes = getLeafNodes(root);
        for (int value : leafNodes) {
            boundaryElements.add(value);
        }

        List<Integer> rightBoundary = getRightBoundaryElements(root.right);
        for (int value : rightBoundary) {
            boundaryElements.add(value);
        }

        return boundaryElements;
    }

    private List<Integer> getLeftBoundaryElements(TreeNode root) {
        List<Integer> leftBoundary = new ArrayList<>();
        TreeNode processingNode = root;

        // Stop at leaves so they are emitted only once by getLeafNodes.
        while (processingNode != null && (processingNode.left != null || processingNode.right != null)) {
            leftBoundary.add(processingNode.val);
            if (processingNode.left != null) {
                processingNode = processingNode.left;
            } else if (processingNode.right != null) {
                processingNode = processingNode.right;
            }
        }

        return leftBoundary;
    }

    private List<Integer> getLeafNodes(TreeNode root) {
        List<Integer> leafNodes = new ArrayList<>();
        // Used strictly as a LIFO stack (push/pop) for preorder DFS.
        Deque<TreeNode> processingStack = new ArrayDeque<>();

        if (root != null) {
            processingStack.push(root);
        }

        while (!processingStack.isEmpty()) {
            TreeNode elementProcessing = processingStack.pop();
            if (elementProcessing.left == null && elementProcessing.right == null) {
                leafNodes.add(elementProcessing.val);
            } else {
                // Push right before left so left subtrees are popped and visited first.
                if (elementProcessing.right != null) {
                    processingStack.push(elementProcessing.right);
                }
                if (elementProcessing.left != null) {
                    processingStack.push(elementProcessing.left);
                }
            }
        }

        return leafNodes;
    }

    private List<Integer> getRightBoundaryElements(TreeNode root) {
        List<Integer> rightBoundary = new ArrayList<>();
        TreeNode processingNode = root;

        // Collect top-down excluding leaves, then reverse for anti-clockwise order.
        while (processingNode != null && (processingNode.left != null || processingNode.right != null)) {
            rightBoundary.add(processingNode.val);
            if (processingNode.right != null) {
                processingNode = processingNode.right;
            } else if (processingNode.left != null) {
                processingNode = processingNode.left;
            }
        }

        Collections.reverse(rightBoundary);
        return rightBoundary;
    }

    // -------------------------------------------------------------------------
    // Streamlined optimal reference 1: 3-pass direct-append + shared isLeaf()
    // -------------------------------------------------------------------------

    /**
     * Same optimal 3-pass decomposition as above, refined for interviews:
     * - Extracts `isLeaf` instead of repeating the null-child check.
     * - Writes root, left boundary, and leaves straight into `result` with no
     *   extra intermediate lists; only the right boundary uses a temp list.
     * - Avoids recursion-stack overflow risk on deeply skewed trees.
     *
     * Time: O(n), Auxiliary space: O(H) excluding the O(n) output list.
     */
    public ArrayList<Integer> boundaryTraversalStreamlined(TreeNode root) {
        ArrayList<Integer> result = new ArrayList<>();
        if (root == null) {
            return result;
        }
        if (!isLeaf(root)) {
            result.add(root.val);
        }

        addLeftBoundary(root.left, result);
        addLeavesIterative(root, result);
        addRightBoundary(root.right, result);
        return result;
    }

    private static boolean isLeaf(TreeNode node) {
        return node.left == null && node.right == null;
    }

    private void addLeftBoundary(TreeNode curr, List<Integer> result) {
        while (curr != null) {
            if (!isLeaf(curr)) {
                result.add(curr.val);
            }
            curr = (curr.left != null) ? curr.left : curr.right;
        }
    }

    private void addLeavesIterative(TreeNode root, List<Integer> result) {
        Deque<TreeNode> stack = new ArrayDeque<>();
        stack.push(root);
        while (!stack.isEmpty()) {
            TreeNode curr = stack.pop();
            if (isLeaf(curr)) {
                result.add(curr.val);
            } else {
                if (curr.right != null) {
                    stack.push(curr.right);
                }
                if (curr.left != null) {
                    stack.push(curr.left);
                }
            }
        }
    }

    private void addRightBoundary(TreeNode curr, List<Integer> result) {
        List<Integer> temp = new ArrayList<>();
        while (curr != null) {
            if (!isLeaf(curr)) {
                temp.add(curr.val);
            }
            curr = (curr.right != null) ? curr.right : curr.left;
        }
        // Append in reverse without even mutating `temp`.
        for (int i = temp.size() - 1; i >= 0; i--) {
            result.add(temp.get(i));
        }
    }

    // -------------------------------------------------------------------------
    // Optimal reference 2: Single-pass DFS with (isLeft, isRight) flags
    // -------------------------------------------------------------------------

    /**
     * Visits every node in a single DFS pass using boundary flags:
     * - Preorder (before children): emit non-leaf left-boundary nodes top-down.
     * - Leaf: emit every leaf exactly once left-to-right.
     * - Postorder (after children): emit non-leaf right-boundary nodes bottom-up,
     *   naturally producing the reversed right boundary with no temp list.
     *
     * Flag propagation invariant:
     * - Starting `root.left` with `(true, false)` and `root.right` with
     *   `(false, true)` ensures `isLeft` and `isRight` are never both true.
     * - A left child inherits `isLeft`, and inherits `isRight` only if its
     *   parent has no right child (so the right boundary bends inward).
     * - A right child inherits `isRight`, and inherits `isLeft` only if its
     *   parent has no left child (so the left boundary bends inward).
     *
     * Time: O(n), Auxiliary space: O(H) call stack (no extra temp list).
     * Note: The 3-pass version above is usually preferred in interviews because
     * each phase is isolated and easier to verify/debug under time pressure.
     */
    public ArrayList<Integer> boundaryTraversalSinglePassDfs(TreeNode root) {
        ArrayList<Integer> result = new ArrayList<>();
        if (root == null) {
            return result;
        }
        if (isLeaf(root)) {
            result.add(root.val);
            return result;
        }

        result.add(root.val);
        dfsBoundary(root.left, true, false, result);
        dfsBoundary(root.right, false, true, result);
        return result;
    }

    private void dfsBoundary(TreeNode node, boolean isLeft, boolean isRight, List<Integer> result) {
        if (node == null) {
            return;
        }
        if (isLeaf(node)) {
            result.add(node.val);
            return;
        }

        if (isLeft) {
            result.add(node.val);
        }

        dfsBoundary(node.left, isLeft, isRight && node.right == null, result);
        dfsBoundary(node.right, isLeft && node.left == null, isRight, result);

        if (isRight) {
            result.add(node.val);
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
            BoundaryTraversalOfBinaryTree sol,
            String name,
            TreeNode root,
            List<Integer> expected) {
        List<Integer> mainRes = sol.boundaryTraversal(root);
        List<Integer> streamlinedRes = sol.boundaryTraversalStreamlined(root);
        List<Integer> singlePassRes = sol.boundaryTraversalSinglePassDfs(root);

        boolean ok = mainRes.equals(expected)
                && streamlinedRes.equals(expected)
                && singlePassRes.equals(expected);
        System.out.println((ok ? "PASS" : "FAIL") + " | " + name + " -> " + mainRes);
        if (!ok) {
            throw new AssertionError(name
                    + " expected=" + expected
                    + " main=" + mainRes
                    + " streamlined=" + streamlinedRes
                    + " singlePass=" + singlePassRes);
        }
    }

    public static void main(String[] args) {
        BoundaryTraversalOfBinaryTree sol = new BoundaryTraversalOfBinaryTree();

        verifyCase(sol, "Empty tree", buildTree(), Arrays.asList());
        verifyCase(sol, "Single node", buildTree(1), Arrays.asList(1));
        verifyCase(
                sol,
                "Complete 3-level",
                buildTree(1, 2, 3, 4, 5, 6, 7),
                Arrays.asList(1, 2, 4, 5, 6, 7, 3));
        verifyCase(
                sol,
                "Left-only skewed",
                buildTree(1, 2, null, 3),
                Arrays.asList(1, 2, 3));
        verifyCase(
                sol,
                "Right-only skewed",
                buildTree(1, null, 2, null, 3),
                Arrays.asList(1, 3, 2));
        verifyCase(
                sol,
                "Zigzag inner boundaries",
                buildTree(1, 2, 3, null, 4, 5, null, 6, null, null, 7),
                Arrays.asList(1, 2, 4, 6, 7, 5, 3));
    }
}
