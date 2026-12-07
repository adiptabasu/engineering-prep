# AVL and self-balancing trees

## 1. Why self-balancing trees exist

Plain BST operations take $O(H)$ time. If keys are inserted in sorted order (`1, 2, 3, 4, 5`), a plain BST degrades into a skewed linked list of height $H = n$, making search/insert/delete $O(n)$ instead of $O(\log n)$.

An **AVL tree** (Adelson-Velsky and Landis) keeps height strictly $O(\log n)$ by enforcing at **every** node:

$$\text{balanceFactor}(u) = \text{height}(u.\text{left}) - \text{height}(u.\text{right}) \in \{-1, 0, +1\}$$

*(Using convention `height(null) = 0` and `height(leaf) = 1`, or `height(null) = -1` and `height(leaf) = 0`—pick one and stay consistent everywhere!)*

## 2. Primitive rotations (preserve BST inorder!)

Rotations restructure pointers in **$O(1)$ time** while keeping the **exact same inorder sequence** (`A < x < B < y < C`):

```text
Right Rotation (fixes Left-heavy):          Left Rotation (fixes Right-heavy):

        y                                         x
       / \                                       / \
      x   C        -- rightRotate(y) -->        A   y
     / \           <-- leftRotate(x) --            / \
    A   B                                         B   C
```

Notice what happens to subtree `B` (the middle child): it detaches from `x` and attaches as the left child of `y` (for right rotation), preserving `A < x < B < y < C`. Always update the height of the lowered node first, then the new root!

## 3. The 4 imbalance cases (`LL`, `RR`, `LR`, `RL`)

When `|bf(u)| > 1`, identify which child and grandchild caused the imbalance:

| Case | Condition at unbalanced `u` | Fix |
|---|---|---|
| **LL** (Left-Left) | `bf(u) > 1` and left child is left-heavy (`bf(u.left) >= 0` or `key < u.left.val`) | **Single Right Rotate** on `u` |
| **RR** (Right-Right) | `bf(u) < -1` and right child is right-heavy (`bf(u.right) <= 0` or `key > u.right.val`) | **Single Left Rotate** on `u` |
| **LR** (Left-Right) | `bf(u) > 1` and left child is right-heavy (`bf(u.left) < 0` or `key > u.left.val`) | **Left Rotate `u.left`**, then **Right Rotate `u`** |
| **RL** (Right-Left) | `bf(u) < -1` and right child is left-heavy (`bf(u.right) > 0` or `key < u.right.val`) | **Right Rotate `u.right`**, then **Left Rotate `u`** |

```text
LR Double Rotation:
    z                 z                 y
   /                 /                 / \
  x     -- L(x) ->  y    -- R(z) ->   x   z
   \               /
    y             x
```

## 4. AVL Insertion vs. AVL Deletion

- **AVL Insertion:**
  1. Perform standard recursive BST insertion.
  2. On the way back up, update `u.height = 1 + max(height(u.left), height(u.right))`.
  3. Compute `bf = height(u.left) - height(u.right)` and apply the matching `LL / RR / LR / RL` rotation.
  *(Fact: at most **one** rotation (single or double) restores balance for the entire tree after insertion!)*

- **AVL Deletion:**
  1. Perform standard recursive BST deletion (0, 1, or 2 children using inorder successor).
  2. On the way back up, update height and rebalance **every** ancestor whose `|bf| > 1` (unlike insertion, deletion can trigger rotations at multiple ancestors up to the root!).
  3. **Crucial `bf(child) == 0` detail:** during deletion, if `bf(u) > 1` and `bf(u.left) == 0`, treat it as **LL** (single right rotation); if `bf(u) < -1` and `bf(u.right) == 0`, treat it as **RR** (single left rotation). Comparing balance factors (`bf(u.left) >= 0`, `bf(u.right) <= 0`) handles both insertion and deletion cleanly!

## 5. Offline balancing (`Balance a Binary Search Tree`)

If you already have an entire unbalanced BST and just need a balanced BST once (without online insert/delete rotations):
1. Run an **Inorder traversal** to collect all values in sorted order in $O(n)$.
2. Recursively pick the midpoint `mid = (low + high) / 2` as root, building `[low, mid - 1]` as left and `[mid + 1, high]` as right in $O(n)$ time.
