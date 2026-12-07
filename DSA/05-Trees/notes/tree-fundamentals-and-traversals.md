# Tree fundamentals and traversals

## 1. Core terminology

A **tree** is a connected, acyclic hierarchical graph. In a **binary tree**, every node has at most two children (`left` and `right`).

```text
          1          <- root (depth 0)
        /   \
       2     3       <- internal nodes (depth 1)
      / \     \
     4   5     6     <- leaves (no children; height 0)
```

- **Depth of node `u`:** number of edges from the root to `u` (`depth(root) = 0`).
- **Height of node `u`:** longest downward path from `u` to a leaf (counted in edges `0` at leaf, or in nodes `1` at leaf—problems like `Maximum Depth` count **nodes**, so `null` has depth `0` and a single node has depth `1`).
- **Subtree:** a node together with all of its descendants. Almost every recursive tree algorithm treats `left` and `right` as smaller independent trees.

## 2. Types of binary trees

- **Full (strict) binary tree:** every node has either `0` or `2` children (never `1`).
- **Complete binary tree:** all levels are completely filled except possibly the last level, and the last level is filled strictly from left to right (used in Heaps and `Count Complete Tree Nodes`).
- **Perfect binary tree:** every internal node has `2` children and all leaves sit at the exact same level ($2^{h} - 1$ nodes if height is `h` in nodes).
- **Balanced binary tree:** for every node, $|\text{height}(\text{left}) - \text{height}(\text{right})| \le 1$. Guarantees height $O(\log n)$.
- **Degenerate (skewed) tree:** every node has at most one child—structurally identical to a linked list, giving worst-case height $O(n)$.

## 3. Linked vs. array representation

1. **Linked node representation** (standard in Java):
   ```java
   class TreeNode {
       int val;
       TreeNode left, right;
   }
   ```
   Space is $O(n)$, works cleanly for sparse or skewed trees.

2. **Array representation** (used in Heaps and `Maximum Width of Binary Tree`):
   - **0-indexed:** root at `0`; for index `i`, `left = 2 * i + 1`, `right = 2 * i + 2`, `parent = (i - 1) / 2`.
   - **1-indexed:** root at `1`; for index `i`, `left = 2 * i`, `right = 2 * i + 1`, `parent = i / 2`.
   - A skewed tree of $n$ nodes would waste $O(2^n)$ array slots, so array storage is best only for **complete** binary trees—but the **numbering formula** is invaluable for width/indexing problems.

## 4. Depth-First Search (DFS) traversals

DFS visits a subtree completely before backtracking. The three classic orders differ only in **when the current node is processed**:

- **Preorder (`Root -> Left -> Right`):** process parent before children (top-down state, copying/serializing structure).
- **Inorder (`Left -> Root -> Right`):** processes BSTs in **sorted ascending order**.
- **Postorder (`Left -> Right -> Root`):** children finish before parent (bottom-up height, deletion, Tree DP).

### Iterative DFS (explicit stack)

Recursive DFS uses the call stack (`O(H)` space, where `H` is tree height). To write it iteratively:
- **Iterative Preorder (1 stack):** push `root`; pop `node`, record `node.val`, then push `right` first and `left` second (so `left` is popped first).
- **Iterative Inorder (1 stack):** walk down `curr = curr.left` pushing nodes until `null`; pop top, record value, then step to `curr = top.right`.
- **Iterative Postorder (2 stacks):** run modified preorder `Root -> Right -> Left` onto `stack2`; popping `stack2` reverses it to `Left -> Right -> Root`.
- **Iterative Postorder (1 stack):** keep a `prev` pointer (or check `curr.right == null || curr.right == prev`) to know whether you are returning from the right subtree.

## 5. Breadth-First Search (BFS / Level Order)

BFS visits nodes layer by layer using a FIFO `Queue`:

```text
push root into queue
while queue is not empty:
    levelSize = queue.size()     // snapshot ONLY the current level
    repeat levelSize times:
        node = queue.poll()
        process(node)
        if node.left != null: queue.offer(node.left)
        if node.right != null: queue.offer(node.right)
```

Snapshotting `levelSize` separates one level from the next. Space is $O(W)$, where $W$ is the maximum width of the tree (up to $n / 2$ in a complete tree).

## 6. Morris Traversal ($O(1)$ auxiliary space)

Both recursion and an explicit stack need $O(H)$ memory to remember where to return after finishing `curr.left`. **Morris traversal** borrows the unused `null` right pointer of the **inorder predecessor** (the rightmost node in `curr.left`) as a temporary return thread, then restores it to `null`:

- If `curr.left == null`: record `curr.val` and move `curr = curr.right`.
- Else, find `pred` = rightmost node in `curr.left` (stopping before `pred.right == curr`):
  - If `pred.right == null`: create thread `pred.right = curr`, (for **preorder**, record `curr.val` here), and move `curr = curr.left`.
  - If `pred.right == curr`: remove thread `pred.right = null`, (for **inorder**, record `curr.val` here), and move `curr = curr.right`.

Each edge is traversed at most 3 times, so time is $O(n)$ and extra space is **$O(1)$** (leaving the tree unmodified on exit).
