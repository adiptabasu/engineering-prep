# Paths, LCA, distance, and construction

## 1. Root-to-node / root-to-leaf paths

- **Backtracking pattern (`Path Sum II`, `Root to Leaf Paths`):**
  1. Add `node.val` to `currentPath`.
  2. Check leaf/target condition (`node.left == null && node.right == null`).
  3. Recurse on `left` and `right`.
  4. **Pop** `node.val` from `currentPath` before returning so sibling branches see a clean state.
  *(Remember to copy `new ArrayList<>(currentPath)` when recording a match!)*

- **Any-node-to-descendant sum (`Path Sum III`):**
  Reuse the **prefix-sum + frequency map** technique from Arrays: carry `runningSum` down DFS, check `map.getOrDefault(runningSum - targetSum, 0)`, increment `map[runningSum]` before recursing into children, and **decrement** `map[runningSum]` on backtrack so sibling subtrees do not share prefix sums.

## 2. Lowest Common Ancestor (LCA) in a Binary Tree

Postorder search on `(root, p, q)`:
- Base case: if `root == null || root == p || root == q`, return `root`.
- Recurse `left = lca(root.left, p, q)` and `right = lca(root.right, p, q)`.
- If **both** `left != null` and `right != null`, `p` and `q` lie in opposite subtrees, so `root` is their LCA.
- Otherwise return whichever side is non-null (either the LCA already found below, or the single target found so far).

## 3. Radial distance in a tree (`Distance K` & `Burning Tree`)

A binary tree only stores downward pointers (`left`, `right`), not upward pointers (`parent`). To move radially in **all three directions** (`left`, `right`, `parent`):
1. Run one DFS/BFS to populate `Map<TreeNode, TreeNode> parentMap`.
2. Start a BFS from `target` using a `visited` set (so you never bounce back along the same edge), expanding `left`, `right`, and `parentMap.get(curr)` level by level.
   - At level `k`: the queue contains all nodes at **distance `k`**.
   - Until queue empties: `levels - 1` gives the **minimum time to burn** the tree.

## 4. Maximum Width & Complete Tree Node Count

- **Maximum Width:** assign 0-based/1-based array indices (`2*i`, `2*i+1`). To prevent `long`/`int` overflow on deep skewed trees, normalize every level by subtracting `minIdx` of that level: `normIdx = currIdx - minIdx`. Width of the level is `lastIdx - firstIdx + 1`.
- **Count Complete Tree Nodes ($O(\log^2 n)$):** measure `leftHeight` (walking left edges) and `rightHeight` (walking right edges). If `leftHeight == rightHeight`, the subtree is a **perfect binary tree** of size `(1 << leftHeight) - 1`—return immediately without recursing inside it! Otherwise return `1 + count(left) + count(right)` (at least one of the two children is guaranteed perfect).

## 5. Rebuilding, serializing, and flattening

- **Preorder + Inorder** / **Postorder + Inorder:** always uniquely determine a binary tree (when values are unique). The root sits at the front of Preorder (or back of Postorder); finding that root in Inorder splits left and right subtrees cleanly. Use a `HashMap<Integer, Integer>` on Inorder indices to keep construction $O(n)$ instead of $O(n^2)$.
- **Preorder + Postorder:** *cannot* distinguish a single left child from a single right child in general, **unless the tree is known to be full** (0 or 2 children per node) or any valid matching tree is accepted (`LC 889`): `preorder[1]` is the root of the left subtree, so locating it in `postorder` gives the left subtree size!
- **Serialize & Deserialize:** record `null` children explicitly (e.g., `"#"` separated by `","`) using BFS or preorder DFS so shape is uniquely recoverable.
- **Flatten Binary Tree to Linked List:** reverse postorder (`right -> left -> root`) carrying a `prev` head pointer sets `root.right = prev; root.left = null; prev = root;` in $O(n)$ time and $O(H)$ space (or $O(1)$ space by wiring the left subtree's rightmost node to `curr.right` like Morris).
