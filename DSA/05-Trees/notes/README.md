# Trees notes

These notes cover Binary Trees, Binary Search Trees (BSTs), Self-Balancing AVL Trees, and Tree DP from first principles. They use plain-language definitions, small ASCII tree traces, and language-neutral reasoning alongside Java `TreeNode` details. Use the [Trees study plan](../README.md) for the full 6-stage problem list.

## Suggested reading order

1. Start with [Tree fundamentals and traversals](tree-fundamentals-and-traversals.md) for terminology, tree types, linked vs. array representation, DFS/BFS traversals, and Morris $O(1)$ traversal.
2. Read [Structural recursion and Tree DP](structural-recursion-and-subtree-dp.md) to master top-down vs. bottom-up return values, path-sum/diameter patterns, and multi-state Tree DP.
3. Read [Views, boundary, and coordinate traversals](views-boundaries-and-coordinates.md) for level parity, boundary decomposition, and `(col, row)` horizontal-distance grids.
4. Read [Paths, LCA, distance, and construction](paths-lca-distance-and-construction.md) for backtracking paths, Lowest Common Ancestor, parent-pointer radial BFS, and rebuilding trees from traversals.
5. Read [Binary Search Trees (BST)](binary-search-trees.md) for the BST ordering invariant, insertion/deletion, bounded construction, $O(H)$ iterators, and `Largest BST`.
6. Read [AVL and self-balancing trees](avl-and-self-balancing-trees.md) for balance factors, LL/RR/LR/RL rotations, AVL insertion/deletion, and rebuilding balanced BSTs.

## Notes overview

| Note | Main ideas | Study plan stages |
|---|---|---|
| [Tree fundamentals and traversals](tree-fundamentals-and-traversals.md) | Terminology, tree types, array indexing, recursive/iterative DFS, BFS level order, Morris traversal | Stage 1 (#1–5) |
| [Structural recursion and Tree DP](structural-recursion-and-subtree-dp.md) | Bottom-up height/diameter, negative-branch clamping, dual-tree recursion, Tree DP state tuples | Stage 2 (#6–12) & Stage 6 (#49–50) |
| [Views, boundary, and coordinate traversals](views-boundaries-and-coordinates.md) | Zigzag BFS, anti-clockwise boundary, `(col, row)` vertical order, top/bottom/side views | Stage 3 (#13–18) |
| [Paths, LCA, distance, and construction](paths-lca-distance-and-construction.md) | Path backtracking, prefix-sum DFS, LCA, parent-map BFS, complete tree count, Pre/In/Post construction, serialize, flatten | Stage 4 (#19–31) |
| [Binary Search Trees (BST)](binary-search-trees.md) | `left < root < right` invariant, search/ceil/floor, insert/delete, range validation, preorder/postorder build, BST iterator, recover/largest BST | Stage 5 (#32–45) |
| [AVL and self-balancing trees](avl-and-self-balancing-trees.md) | Height balance factor, LL/RR/LR/RL rotations, AVL insert/delete rebalancing, inorder BST balancing | Stage 6 (#46–48) |

## Re-solving checklist

1. Identify the traversal order needed: preorder (top-down), inorder (sorted BST), postorder (bottom-up), or BFS (level/distance).
2. Write down what each recursive call **receives** (parameters/bounds) and **returns** (height, boolean, node, or tuple).
3. Verify the `null` base case vs. single-node leaf case before writing recursive logic.
4. For BSTs, confirm you enforce ancestor bounds `(min, max)`, not only immediate child comparisons.
5. For AVL rotations, verify which imbalance (`LL`, `RR`, `LR`, `RL`) triggered and update heights bottom-up after rotating.
6. State time complexity (`O(n)` vs. `O(H)` vs. `O(\log n)`) and auxiliary stack/queue space (`O(H)` skewed vs. `O(W)` BFS width).
