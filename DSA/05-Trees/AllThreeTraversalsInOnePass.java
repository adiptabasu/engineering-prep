import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.List;
import java.util.Queue;

/**
 * Striver L13: Preorder, Inorder, and Postorder Traversals in One Pass
 * Reference exercise alongside Stage 1 (DSA/05-Trees/README.md)
 *
 * Problem:
 * Given the root of a binary tree, compute its Preorder (Root -> Left -> Right),
 * Inorder (Left -> Root -> Right), and Postorder (Left -> Right -> Root)
 * traversals simultaneously in a single DFS pass using one explicit stack.
 *
 * Approach:
 * Store `(TreeNode node, int state)` pairs on an explicit `ArrayDeque` stack,
 * starting with `(root, 1)`:
 * - State 1 (first visit): append `node.val` to `preOrder`, increment state to 2,
 *   push the pair back, and push `(node.left, 1)` if `node.left != null`.
 * - State 2 (returned from left): append `node.val` to `inOrder`, increment
 *   state to 3, push the pair back, and push `(node.right, 1)` if `node.right != null`.
 * - State 3 (returned from right): append `node.val` to `postOrder` and leave
 *   it popped.
 *
 * Key insight / invariant:
 * - Recursive DFS touches every node three times (before left, between left and
 *   right, and after right). Encoding that visit count as `state` in `{1, 2, 3}`
 *   lets one explicit stack drive all three traversal orders at once.
 * - `processList` uses `push()` and `pop()` on the head of `ArrayDeque` (LIFO).
 *
 * Edge cases:
 * - Empty tree (`root == null`): returns `[]` here; if a caller expects three
 *   empty inner lists `[[], [], []]`, guard only `processList.push(...)` with
 *   `if (root != null)` instead of returning early.
 * - Single-node tree and left/right-skewed trees.
 *
 * Complexity:
 * - Time: O(n) — each of the n nodes is processed at states 1, 2, and 3 (3n
 *   stack pops total).
 * - Auxiliary space: O(H) for `processList` along the current root-to-node path
 *   (O(log n) balanced, O(n) worst-case skewed), excluding the O(n) output lists.
 */
public class AllThreeTraversalsInOnePass {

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

    static class Pair {
        TreeNode node;
        int state;

        Pair(TreeNode node, int state) {
            this.node = node;
            this.state = state;
        }
    }

    /**
     * Single-stack 3-state machine computing [preOrder, inOrder, postOrder] in one pass.
     */
    public List<List<Integer>> allThreeTraversals(TreeNode root) {
        List<Integer> preOrder = new ArrayList<>();
        List<Integer> inOrder = new ArrayList<>();
        List<Integer> postOrder = new ArrayList<>();
        List<List<Integer>> returnList = new ArrayList<>();

        if (root == null) {
            return returnList;
        }

        Deque<Pair> processList = new ArrayDeque<>();
        processList.push(new Pair(root, 1));

        while (!processList.isEmpty()) {
            Pair currentData = processList.pop();
            if (currentData.state == 1) {
                // First touch: record preorder, advance to state 2, then descend left.
                preOrder.add(currentData.node.val);
                currentData.state++;
                processList.push(currentData);

                if (currentData.node.left != null) {
                    processList.push(new Pair(currentData.node.left, 1));
                }
            } else if (currentData.state == 2) {
                // Left subtree finished: record inorder, advance to state 3, then descend right.
                inOrder.add(currentData.node.val);
                currentData.state++;
                processList.push(currentData);

                if (currentData.node.right != null) {
                    processList.push(new Pair(currentData.node.right, 1));
                }
            } else {
                // Both subtrees finished: record postorder and keep node popped.
                postOrder.add(currentData.node.val);
            }
        }

        returnList.add(preOrder);
        returnList.add(inOrder);
        returnList.add(postOrder);

        return returnList;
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
            AllThreeTraversalsInOnePass sol,
            String name,
            TreeNode root,
            List<List<Integer>> expected) {
        List<List<Integer>> actual = sol.allThreeTraversals(root);
        boolean ok = actual.equals(expected);
        System.out.println((ok ? "PASS" : "FAIL") + " | " + name + " -> " + actual);
    }

    public static void main(String[] args) {
        AllThreeTraversalsInOnePass sol = new AllThreeTraversalsInOnePass();

        verifyCase(sol, "Empty tree", buildTree(), Arrays.asList());
        verifyCase(
                sol,
                "Single node",
                buildTree(1),
                Arrays.asList(Arrays.asList(1), Arrays.asList(1), Arrays.asList(1)));
        verifyCase(
                sol,
                "5-node tree",
                buildTree(1, 2, 3, 4, 5),
                Arrays.asList(
                        Arrays.asList(1, 2, 4, 5, 3),
                        Arrays.asList(4, 2, 5, 1, 3),
                        Arrays.asList(4, 5, 2, 3, 1)));
        verifyCase(
                sol,
                "Right-then-left",
                buildTree(1, null, 2, 3),
                Arrays.asList(
                        Arrays.asList(1, 2, 3),
                        Arrays.asList(1, 3, 2),
                        Arrays.asList(3, 2, 1)));
    }
}
