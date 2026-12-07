# Structural recursion and Tree DP

## 1. Two directions of tree recursion

When designing a recursive tree function, decide upfront whether information flows **down** or **up**:

- **Top-down (preorder):** parent passes partial state (current depth, path sum so far, `(min, max)` BST bounds) down to children.
- **Bottom-up (postorder):** children compute and return subtree answers (height, size, validity, gain) up to the parent, which combines them.

## 2. Returning a value vs. updating a global answer

In problems like **Diameter of Binary Tree** and **Maximum Path Sum**, the path you need to **maximize** can bend through a node (`left -> node -> right`), whereas the path you can **return** to a parent can only go down **one** branch (`node + max(left, right)`).

```text
        parent
          |
         node          <- curved path through node = leftGain + node.val + rightGain
        /    \            value returned to parent  = node.val + max(leftGain, rightGain)
   leftGain  rightGain
```

**Pitfall in Maximum Path Sum:** if a subtree's best downward sum is negative, including it hurts the total. Clamp it at zero: `max(0, dfs(child))` (while keeping the global `best` initialized to `Integer.MIN_VALUE` so all-negative trees still return the largest single node).

## 3. Early-exit sentinel for `Balanced Binary Tree`

A naive balance check computes `height(left)` and `height(right)` at every node, costing $O(n^2)$ on skewed trees. Instead, combine height calculation and balance verification into one $O(n)$ bottom-up pass:

- Return the real subtree height if balanced.
- Return **`-1`** immediately as soon as either child returns `-1` or `|leftHeight - rightHeight| > 1`.

## 4. Dual-tree recursion

For **Same Tree**, **Symmetric Tree**, and **Subtree of Another Tree**, recurse on two pointers `(p, q)` simultaneously:

- Both `null` → `true`
- Only one `null` or `p.val != q.val` → `false`
- Otherwise combine `check(p.left, q.left)` and `check(p.right, q.right)` (or mirrored pairs `(p.left, q.right)` and `(p.right, q.left)` for symmetry).

## 5. Multi-state Tree DP

Sometimes one `int` return value isn't enough because the parent's optimal choice depends on **which state** the child chose. Return a small fixed array or tuple per node:

### Example: House Robber III
Each node returns `int[2] = {robThisNode, skipThisNode}`:
- `robThisNode = node.val + left[1] + right[1]` (if you rob `node`, both children must be skipped).
- `skipThisNode = max(left[0], left[1]) + max(right[0], right[1])` (if you skip `node`, each child can freely choose its best).

### Example: Binary Tree Cameras
Each node returns one of 3 states bottom-up:
- `0` = **needs camera** (not covered yet — parent *must* place a camera)
- `1` = **has camera** (covers itself, parent, and children)
- `2` = **covered without camera** (`null` leaves naturally return `2`, so leaf parents don't waste cameras on `null`)

If either child is `0`, place a camera at the current node (`cameras++`, return `1`). Else if either child is `1`, current node is covered (`return 2`). Otherwise both children are `2`, so defer to the parent (`return 0` — and check if the root itself ended at `0`).
