# Trees learning journal

Add new entries at the **top (newest-first)**. See [README.md](README.md) for the full Trees & BST study plan (covering `Jenny 5.1–5.15`, `Striver L1–L53`, AVL rotations, and Tree DP).

## Problem and session log (newest-first)

| Date | Problem | Solution | Approach & guidance needed | Learner reports accepted? | Revisit |
|---|---|---|---|---|---|
| 2026-12-08 | [Binary Tree Preorder Traversal](https://leetcode.com/problems/binary-tree-preorder-traversal/) | [BinaryTreePreorderTraversal.java](BinaryTreePreorderTraversal.java) | Wrote recursive DFS (`Root -> Left -> Right` with shared list) and 1-stack iterative DFS pushing `right` before `left`; spotted and fixed reading `root` instead of `currentRoot` inside the iterative loop. | Yes (recursive & iterative) | Explain why stack space is `O(H)` (`O(log n)` balanced vs `O(n)` skewed), why `right` is pushed before `left`, and revisit `O(1)` Morris preorder later. |
