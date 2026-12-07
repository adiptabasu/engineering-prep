# Views, boundary, and coordinate traversals

## 1. Level-based traversals (Zigzag & Side Views)

### Zigzag Level Order
Use standard level-order BFS with a `leftToRight` boolean toggled after each level:
- Either fill a pre-sized array `row[idx]` where `idx = leftToRight ? i : (levelSize - 1 - i)`, or use `LinkedList` (`addLast` vs `addFirst`).

### Left View & Right View
- **Right View:** last node of each BFS level (or first node seen at each `depth` in `Root -> Right -> Left` DFS when `depth == result.size()`).
- **Left View:** first node of each BFS level (or first node seen at each `depth` in `Root -> Left -> Right` DFS).

DFS gives $O(H)$ space instead of BFS's $O(W)$, while BFS avoids recursion stack overflow on deep skewed trees.

## 2. Boundary Traversal (Anti-clockwise)

Break the boundary into **three non-overlapping parts** (starting with `root` if it is not a leaf):

1. **Left boundary (top-down):** step `curr.left != null ? curr.left : curr.right`, stopping before leaves.
2. **All leaves (left-to-right):** simple preorder/inorder DFS collecting nodes with `left == null && right == null`.
3. **Right boundary (bottom-up):** step `curr.right != null ? curr.right : curr.left`, stopping before leaves, and append in **reverse** order (using a stack or reversing the collected list).

Excluding leaves from parts 1 and 3 guarantees no corner leaf is added twice.

## 3. Coordinate grid: `(col, row)`

Assign coordinates to every node starting at `(col = 0, row = 0)` for the root:
- Moving to `left` child: `(col - 1, row + 1)`
- Moving to `right` child: `(col + 1, row + 1)`

```text
        (0,0)
       /     \
  (-1,1)     (1,1)
        \   /
        (0,2)   <- both (0,0) and (0,2) share column 0, sorted by row then value
```

### Vertical Order Traversal
Group nodes by `col` (`TreeMap<Integer, ...>`), then within the same `col` sort by `row` ascending, and finally by `node.val` ascending for ties at the exact same `(col, row)`.

### Top View & Bottom View
Both index strictly by horizontal distance `col` using **BFS** (`Queue` of `(node, col)`):
- **Top View:** record `col -> node.val` **only if `col` is not yet in the map** (the first/highest node at that `col` wins).
- **Bottom View:** **always overwrite** `col -> node.val` as BFS progresses downward (the last/lowest node at that `col` wins).

**Why BFS instead of plain DFS for Top/Bottom View?** In DFS, a deeper node in the left subtree can visit column `+1` *before* a shallower node in the right subtree! BFS visits levels strictly top-to-bottom (`row` increasing), so first-seen is genuinely topmost and last-seen is genuinely bottommost.
