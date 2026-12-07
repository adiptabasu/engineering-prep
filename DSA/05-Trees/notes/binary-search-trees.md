# Binary Search Trees (BST)

## 1. The BST ordering invariant

For **every** node `u` in a BST:
- **Every** value in `u.left`'s entire subtree is strictly `< u.val` (or `<=` depending on duplicate policy; LeetCode uses strict `<`).
- **Every** value in `u.right`'s entire subtree is strictly `> u.val`.

Consequence: an **Inorder traversal (`Left -> Root -> Right`)** visits BST values in **strictly sorted ascending order**, and standard search/insert/ceil/floor run in **$O(H)$** time ($O(\log n)$ when balanced, $O(n)$ when skewed).

## 2. Search, Ceil, Floor & Insert

- **Search:** if `target < root.val` go left; if `target > root.val` go right; else found.
- **Ceil (smallest value `>= key`):** whenever `curr.val >= key`, save `ceil = curr.val` and try going **left** for a tighter match; otherwise go **right**.
- **Floor (largest value `<= key`):** whenever `curr.val <= key`, save `floor = curr.val` and try going **right** for a larger match; otherwise go **left**.
- **Insert:** walk down as in Search until hitting a `null` child pointer, and attach the new node there.

## 3. Delete Node in a BST

Locate the target node, then handle the 3 structural cases:
1. **0 children (leaf):** return `null`.
2. **1 child:** bypass the node and return its single non-null child.
3. **2 children:** find the **inorder successor** (leftmost node in `root.right`, or equivalently the inorder predecessor in `root.left`), copy its value into `root.val`, and recursively delete that successor from `root.right` (which is guaranteed to have at most 1 child!).

## 4. Validate BST — the classic trap

Checking only `node.left.val < node.val < node.right.val` is **wrong**:

```text
      5
     / \
    1   7
       / \
      4   8    <- 4 < 7 locally, but 4 < 5 violates root 5's right subtree!
```

Pass the valid open interval `(minBound, maxBound)` down recursion (using `long` bounds `Long.MIN_VALUE` and `Long.MAX_VALUE` so `Integer.MIN_VALUE` / `Integer.MAX_VALUE` node values pass safely):
- Left child gets `(minBound, root.val)`
- Right child gets `(root.val, maxBound)`

## 5. Construction, LCA & Successor

- **LCA in BST:** walk down until `p` and `q` are no longer on the same side of `curr` (i.e., the first node where one is `<= curr.val` and the other is `>= curr.val`). Time $O(H)$, space $O(1)$ iteratively.
- **Construct BST from Preorder in $O(n)$:** maintain an `upperBound` (initially `Integer.MAX_VALUE`) and a shared index `i`:
  - If `i == pre.length || pre[i] > upperBound`, return `null`.
  - Otherwise create `root = new TreeNode(pre[i++])`, build `root.left` with `upperBound = root.val`, and `root.right` with the parent's `upperBound`.
  - *(Symmetrically, **Construct BST from Postorder** walks from the back using a `lowerBound` and builds `right` before `left`!)*
- **Inorder Successor:** if `p.right != null`, it's the leftmost node of `p.right`; otherwise walk from `root` tracking the last ancestor strictly `> p.val` when stepping left.

## 6. Controlled Iterators, Recover BST & Largest BST

- **BST Iterator ($O(H)$ space):** push the left spine onto a stack; `next()` pops the top node and pushes the left spine of `top.right`. Amortized $O(1)$ per call.
  - Pair a forward iterator (`next()` ascending) and a reverse iterator (`before()` descending via right spines) to solve **Two Sum IV in BST** in $O(n)$ time and $O(H)$ space!
- **Recover BST:** two nodes were swapped, creating either **1 adjacent inversion** or **2 separated inversions** in inorder order (`prev > curr`). Track `first`, `middle` (for adjacent swap), and `last` (for non-adjacent swap), then swap values (`last != null ? last : middle`).
- **Largest BST in a Binary Tree:** postorder returns a tuple `(isBST, minVal, maxVal, size)`:
  - A node forms a valid BST iff `left` and `right` are both valid BSTs and `left.max < root.val < right.min`.
  - Use `(+INF, -INF, 0)` for `null` nodes so leaves always pass.
