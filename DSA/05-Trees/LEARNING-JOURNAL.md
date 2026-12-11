# Trees learning journal

Add new entries at the **top (newest-first)**. See [README.md](README.md) for the full Trees & BST study plan (covering `Jenny 5.1–5.15`, `Striver L1–L53`, AVL rotations, and Tree DP).

## Problem and session log (newest-first)

| Date | Problem | Solution | Approach & guidance needed | Learner reports accepted? | Revisit |
|---|---|---|---|---|---|
| 2026-12-11 | [Binary Tree Postorder Traversal](https://leetcode.com/problems/binary-tree-postorder-traversal/) | [BinaryTreePostorderTraversal.java](BinaryTreePostorderTraversal.java) | Wrote recursive DFS (`Left -> Right -> Root`), 2-stack iterative (fixed `null` guard and `.add()` vs `.push()` on `ArrayDeque`), and 1-stack `temp` iterative (fixed `currentNode == null` to `temp == null`); added cleaner 1-stack `prev`-pointer variant. | Yes (recursive, 2-stack, and 1-stack temp) | Explain `ArrayDeque.add()` vs `push()` in 2-stack reversal, why `temp == stack.peek().right` climbs finished right spines, and trace the `prev`-pointer invariant. |
| 2026-12-09 | [Binary Tree Inorder Traversal](https://leetcode.com/problems/binary-tree-inorder-traversal/) | [BinaryTreeInorderTraversal.java](BinaryTreeInorderTraversal.java) | Wrote recursive DFS (`Left -> Root -> Right`) and 1-stack iterative DFS; fixed `stack.push(node.right)` to `node = node.right;` (removing duplicate/null stack push and stale `node` pointer) and tested with local harness. | Yes | Independently explain why stack nodes are waiting on their left subtree, `O(n)` time / `O(H)` space, and derive `O(1)` Morris inorder later. |
| 2026-12-08 | [Binary Tree Preorder Traversal](https://leetcode.com/problems/binary-tree-preorder-traversal/) | [BinaryTreePreorderTraversal.java](BinaryTreePreorderTraversal.java) | Wrote recursive DFS (`Root -> Left -> Right` with shared list) and 1-stack iterative DFS pushing `right` before `left`; spotted and fixed reading `root` instead of `currentRoot` inside the iterative loop. | Yes (recursive & iterative) | Explain why stack space is `O(H)` (`O(log n)` balanced vs `O(n)` skewed), why `right` is pushed before `left`, and revisit `O(1)` Morris preorder later. |
