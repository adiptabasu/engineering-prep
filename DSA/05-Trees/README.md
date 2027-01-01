# 05 — Trees

**Status: In progress — 19 problem files recorded across #1–#18 (plus 1 multi-traversal helper; Stage 1 core, Stage 2 & Stage 3 complete, Morris $O(1)$ deferred to Stage 4)**

This section covers Binary Trees, Binary Search Trees (BSTs), Self-Balancing Trees (AVL rotations), and Tree DP through progressive problems. Attempt each problem from its prompt before opening a video or editorial, and explain your recursive/iterative invariant, base case, and complexity after solving.

Concept guides and worked dry runs live in the [Trees notes](notes/README.md).

## Primary Study Resources

- **Theory & Fundamentals:** [Tree By Jenny](https://www.youtube.com/playlist?list=PLAuemBFSZV1oE256PESc8ku8MX3xMQYJF) (`Jenny 5.1–5.15`: tree types, array representation, traversal dry runs, Pre+Post construction, BST ops, and AVL rotations/insertion/deletion)
- **Interview Patterns & Coding:** [Striver's Binary Trees & BST Series](https://www.youtube.com/playlist?list=PLgUwDviBIf0q8Hkd7bK2Bpryj2xVJk8Vk) (`Striver L1–L53`: DFS/BFS traversals, iterative & Morris traversals, views, LCA, burn/distance-K, construction, serialization, and BST problems)

Every concept—including CS-theory topics like array representation, Pre+Post reconstruction, and AVL rotations—is paired with concrete problems below.

---

## Study Plan & Problem Progression

### Stage 1 — Foundations & Traversals (`Jenny 5.1–5.6`, `Striver L1–L13, L37`)
Learn tree terminology, types (Full, Complete, Perfect, Balanced, Degenerate), linked vs. array representation (`Jenny 5.4`), recursive & iterative DFS, BFS level order, and Morris $O(1)$-space traversal.

| # | Problem | Source | Focus / Pattern | Status |
|---:|---|---|---|---|
| 1 | [Binary Tree Preorder Traversal](https://leetcode.com/problems/binary-tree-preorder-traversal/) | `Jenny 5.5–5.6` / `Striver L5, L9` | Recursive DFS, then 1-stack iterative preorder | Done ([View](./BinaryTreePreorderTraversal.java)) |
| 2 | [Binary Tree Inorder Traversal](https://leetcode.com/problems/binary-tree-inorder-traversal/) | `Jenny 5.5–5.6` / `Striver L6, L10, L37` | Recursive DFS, 1-stack iterative, then Morris $O(1)$ threaded inorder | Done (recursive & 1-stack: [View](./BinaryTreeInorderTraversal.java); Morris deferred to Stage 4 `L37`) |
| 3 | [Binary Tree Postorder Traversal](https://leetcode.com/problems/binary-tree-postorder-traversal/) | `Jenny 5.5–5.6` / `Striver L7, L11–L12` | Recursive DFS, 2-stack, and 1-stack postorder | Done ([View](./BinaryTreePostorderTraversal.java)) |
| 4 | [Binary Tree Level Order Traversal](https://leetcode.com/problems/binary-tree-level-order-traversal/) | `Striver L8` | Queue-based BFS level by level (plus all-3-in-1 traversal `L13`) | Done ([View](./BinaryTreeLevelOrderTraversal.java); 3-in-1: [View](./AllThreeTraversalsInOnePass.java)) |
| 5 | [Invert Binary Tree](https://leetcode.com/problems/invert-binary-tree/) | Classic warm-up | Swap left/right subtrees via DFS or BFS | Done ([View](./InvertBinaryTree.java)) |

### Stage 2 — Structural Recursion (`Striver L14–L18, L25`)
Practice postorder/bottom-up return values, carrying global bests vs. subtree heights, and dual-tree recursion.

| # | Problem | Source | Focus / Pattern | Status |
|---:|---|---|---|---|
| 6 | [Maximum Depth of Binary Tree](https://leetcode.com/problems/maximum-depth-of-binary-tree/) | `Striver L14` | `1 + max(left, right)` recursive height (and BFS depth) | Done ([View](./MaximumDepthOfBinaryTree.java)) |
| 7 | [Same Tree](https://leetcode.com/problems/same-tree/) | `Striver L18` | Structural + value comparison across two roots | Done ([View](./SameTree.java)) |
| 8 | [Balanced Binary Tree](https://leetcode.com/problems/balanced-binary-tree/) | `Striver L15` | Return `-1` early when imbalanced for $O(n)$ bottom-up check | Done ([View](./BalancedBinaryTree.java)) |
| 9 | [Diameter of Binary Tree](https://leetcode.com/problems/diameter-of-binary-tree/) | `Striver L16` | Track `leftHeight + rightHeight` while returning height | Done ([View](./DiameterOfBinaryTree.java)) |
| 10 | [Binary Tree Maximum Path Sum](https://leetcode.com/problems/binary-tree-maximum-path-sum/) | `Striver L17` | Clamp negative subtree contributions to `0` | Done ([View](./BinaryTreeMaximumPathSum.java)) |
| 11 | [Symmetric Tree](https://leetcode.com/problems/symmetric-tree/) | `Striver L25` | Mirror recursion comparing `(left.left, right.right)` and `(left.right, right.left)` | Done ([View](./SymmetricTree.java)) |
| 12 | [Subtree of Another Tree](https://leetcode.com/problems/subtree-of-another-tree/) | Classic extension | Combine traversal with `Same Tree` check | Done ([View](./SubtreeOfAnotherTree.java)) |

### Stage 3 — Views, Boundary & Coordinate Traversals (`Striver L19–L24`)
Track level parity, horizontal distance `(row, col)` coordinates, and first/last visibility per column or level.

| # | Problem | Source | Focus / Pattern | Status |
|---:|---|---|---|---|
| 13 | [Binary Tree Zigzag Level Order Traversal](https://leetcode.com/problems/binary-tree-zigzag-level-order-traversal/) | `Striver L19` | BFS with alternating insertion direction | Done ([View](./BinaryTreeZigzagLevelOrderTraversal.java)) |
| 14 | [Boundary Traversal of binary tree](https://practice.geeksforgeeks.org/problems/boundary-traversal-of-binary-tree/1) | `Striver L20` | Left boundary (non-leaf) + leaves + reversed right boundary | Done ([View](./BoundaryTraversalOfBinaryTree.java)) |
| 15 | [Vertical Order Traversal of a Binary Tree](https://leetcode.com/problems/vertical-order-traversal-of-a-binary-tree/) | `Striver L21` | Map `(col, row)` with sorted tie-breaking | Done ([View](./VerticalOrderTraversalOfABinaryTree.java)) |
| 16 | [Top View of Binary Tree](https://practice.geeksforgeeks.org/problems/top-view-of-binary-tree/1) | `Striver L22` | BFS + first node seen per horizontal distance `col` | Done ([View](./TopViewOfBinaryTree.java)) |
| 17 | [Bottom View of Binary Tree](https://practice.geeksforgeeks.org/problems/bottom-view-of-binary-tree/1) | `Striver L23` | BFS + overwrite latest node per horizontal distance `col` | Done ([View](./BottomViewOfBinaryTree.java)) |
| 18 | [Binary Tree Right Side View](https://leetcode.com/problems/binary-tree-right-side-view/) & [Left View of Binary Tree](https://practice.geeksforgeeks.org/problems/left-view-of-binary-tree/1) | `Striver L24` | First node visited at each `level` (DFS or BFS) | Done (Right: [View](./BinaryTreeRightSideView.java); Left: [View](./LeftViewOfBinaryTree.java)) |

### Stage 4 — Paths, Ancestors, Distance & Tree Construction (`Jenny 5.4, 5.7–5.9`, `Striver L26–L38`)
Master backtracking on root-to-node paths, LCA, parent-pointer graph conversion, array-index numbering, and rebuilding/serializing trees. *(Note: revisit Morris $O(1)$ Inorder/Preorder traversal (`Striver L37`) right before #31 Flatten Binary Tree to Linked List (`Striver L38`).)*

| # | Problem | Source | Focus / Pattern | Status |
|---:|---|---|---|---|
| 19 | [Path Sum](https://leetcode.com/problems/path-sum/), [Path Sum II](https://leetcode.com/problems/path-sum-ii/) & [Root to Leaf Paths](https://www.geeksforgeeks.org/problems/root-to-leaf-paths/1) | `Striver L26` + classic | Root-to-leaf recursion and backtracking path list | Pending |
| 20 | [Path Sum III](https://leetcode.com/problems/path-sum-iii/) | Classic extension | Prefix-sum frequency map on tree DFS (reuses Arrays pattern) | Pending |
| 21 | [Lowest Common Ancestor of a Binary Tree](https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-tree/) | `Striver L27` | Return non-null match upward; split point is LCA | Pending |
| 22 | [Maximum Width of Binary Tree](https://leetcode.com/problems/maximum-width-of-binary-tree/) | `Striver L28` / `Jenny 5.4` | 0-based / 1-based array-index child numbering (`2*i+1`, `2*i+2`) with per-level offset normalization | Pending |
| 23 | [Children Sum in a Binary Tree](https://www.geeksforgeeks.org/problems/children-sum-parent/1) | `Striver L29` | Verify or enforce parent/children sum invariant | Pending |
| 24 | [All Nodes Distance K in Binary Tree](https://leetcode.com/problems/all-nodes-distance-k-in-binary-tree/) | `Striver L30` | Record parent map, then BFS radially from target | Pending |
| 25 | [Burning Tree](https://www.geeksforgeeks.org/problems/burning-tree/1) | `Striver L31` | Radial BFS from target node counting time layers | Pending |
| 26 | [Count Complete Tree Nodes](https://leetcode.com/problems/count-complete-tree-nodes/) | `Striver L32` | Compare left/right heights to skip perfect subtrees in $O(\log^2 n)$ | Pending |
| 27 | [Construct Binary Tree from Preorder and Inorder Traversal](https://leetcode.com/problems/construct-binary-tree-from-preorder-and-inorder-traversal/) | `Jenny 5.7` / `Striver L33–L34` | Split inorder around preorder root with index map | Pending |
| 28 | [Construct Binary Tree from Inorder and Postorder Traversal](https://leetcode.com/problems/construct-binary-tree-from-inorder-and-postorder-traversal/) | `Jenny 5.8` / `Striver L35` | Split inorder around postorder root from the right | Pending |
| 29 | [Construct Binary Tree from Preorder and Postorder Traversal](https://leetcode.com/problems/construct-binary-tree-from-preorder-and-postorder-traversal/) | `Jenny 5.9` | Use `preorder[1]` in postorder to partition left subtree | Pending |
| 30 | [Serialize and Deserialize Binary Tree](https://leetcode.com/problems/serialize-and-deserialize-binary-tree/) | `Striver L36` | Encode null markers cleanly via BFS or preorder DFS | Pending |
| 31 | [Flatten Binary Tree to Linked List](https://leetcode.com/problems/flatten-binary-tree-to-linked-list/) | `Striver L38` | Reverse postorder (`right -> left -> root`) or Morris rewiring | Pending |

### Stage 5 — Binary Search Trees (`Jenny 5.10–5.12`, `Striver L39–L53`)
Exploit the BST ordering invariant (`left < root < right` and sorted inorder) for $O(H)$ search, mutation, validation, and optimal iterators.

| # | Problem | Source | Focus / Pattern | Status |
|---:|---|---|---|---|
| 32 | [Search in a Binary Search Tree](https://leetcode.com/problems/search-in-a-binary-search-tree/) | `Striver L39–L40` | Guide left/right in $O(H)$ | Pending |
| 33 | [Ceil in BST](https://www.geeksforgeeks.org/problems/implementing-ceil-in-bst/1) & [Floor in BST](https://www.geeksforgeeks.org/problems/floor-in-bst/1) | `Striver L41–L42` | Track candidate while stepping down BST | Pending |
| 34 | [Insert into a Binary Search Tree](https://leetcode.com/problems/insert-into-a-binary-search-tree/) | `Jenny 5.10` / `Striver L43` | Attach at first null child preserving BST invariant | Pending |
| 35 | [Delete Node in a BST](https://leetcode.com/problems/delete-node-in-a-bst/) | `Jenny 5.10` / `Striver L44` | 0/1-child bypass and 2-child inorder-successor replacement | Pending |
| 36 | [Validate Binary Search Tree](https://leetcode.com/problems/validate-binary-search-tree/) | `Striver L46` | Enforce `(minBound, maxBound)` range down recursion (use `long`) | Pending |
| 37 | [Kth Smallest Element in a BST](https://leetcode.com/problems/kth-smallest-element-in-a-bst/) | `Striver L45` | Inorder traversal yields sorted order | Pending |
| 38 | [Lowest Common Ancestor of a Binary Search Tree](https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-search-tree/) | `Striver L47` | First node where `p` and `q` split sides | Pending |
| 39 | [Construct Binary Search Tree from Preorder Traversal](https://leetcode.com/problems/construct-binary-search-tree-from-preorder-traversal/) | `Jenny 5.11` / `Striver L48` | Upper-bound recursion in $O(n)$ | Pending |
| 40 | [Construct BST from Postorder](https://practice.geeksforgeeks.org/problems/construct-bst-from-postorder/1) | `Jenny 5.12` | Lower-bound recursion from back of postorder | Pending |
| 41 | [Inorder Successor in BST](https://practice.geeksforgeeks.org/problems/inorder-successor-in-bst/1) | `Striver L49` | Track smallest ancestor strictly `> target` | Pending |
| 42 | [Binary Search Tree Iterator](https://leetcode.com/problems/binary-search-tree-iterator/) | `Striver L50` | Controlled iterative inorder stack in $O(H)$ space | Pending |
| 43 | [Two Sum IV - Input is a BST](https://leetcode.com/problems/two-sum-iv-input-is-a-bst/) | `Striver L51` | Forward + reverse BST iterators (two pointers in $O(H)$ space) | Pending |
| 44 | [Recover Binary Search Tree](https://leetcode.com/problems/recover-binary-search-tree/) | `Striver L52` | Detect 1 or 2 inorder inversions and swap nodes | Pending |
| 45 | [Largest BST](https://www.geeksforgeeks.org/problems/largest-bst/1) | `Striver L53` | Postorder `(min, max, size)` tuple validation | Pending |

### Stage 6 — Self-Balancing Trees (AVL), Tree DP & Beyond (`Jenny 5.13–5.15` + Extensions)
Learn self-balancing rotations, bottom-up Tree DP state machines, and non-binary/prefix trees through concrete problems.

| # | Problem | Source | Focus / Pattern | Status |
|---:|---|---|---|---|
| 46 | [AVL Tree Insertion](https://practice.geeksforgeeks.org/problems/avl-tree-insertion/1) | `Jenny 5.13–5.14` | Maintain heights, compute balance factor, apply LL / RR / LR / RL rotations | Pending |
| 47 | [AVL Tree Deletion](https://practice.geeksforgeeks.org/problems/avl-tree-deletion/1) | `Jenny 5.15` | BST deletion + bottom-up height update and rotation rebalancing | Pending |
| 48 | [Balance a Binary Search Tree](https://leetcode.com/problems/balance-a-binary-search-tree/) | Balanced BST practice | Collect sorted inorder list and build height-balanced BST | Pending |
| 49 | [House Robber III](https://leetcode.com/problems/house-robber-iii/) | Tree DP | Postorder returns `[withRoot, withoutRoot]` pair | Pending |
| 50 | [Binary Tree Cameras](https://leetcode.com/problems/binary-tree-cameras/) | Tree DP / Greedy | Postorder 3-state machine (uncovered, covered, has-camera) | Pending |
| 51 | [N-ary Tree Level Order Traversal](https://leetcode.com/problems/n-ary-tree-level-order-traversal/) & [Implement Trie (Prefix Tree)](https://leetcode.com/problems/implement-trie-prefix-tree/) | Bridge beyond BT | Generalize BFS to `children` list and introduce prefix trees | Pending |

## Reasoning Checklist

1. Does this problem need **preorder** (top-down state), **inorder** (BST sorted order), **postorder** (bottom-up subtree aggregation), or **BFS** (level/shortest-distance)?
2. What must a subtree return to its parent (a single height/boolean, or a tuple like `(min, max, size)` / `[rob, skip]`)?
3. What is the exact base case for a `null` node vs. a leaf node?
4. For BSTs, how does `left < root < right` rule out an entire subtree or tighten `(min, max)` bounds?
5. For AVL rotations, which imbalance case (`LL`, `RR`, `LR`, `RL`) occurred and which node becomes the new subtree root?

Use [`../PROBLEMS.md`](../PROBLEMS.md) for the central problem index and [LEARNING-JOURNAL.md](./LEARNING-JOURNAL.md) for dated attempt history.
