# Learning home

## Goal

Build a strong software engineering foundation through steady, durable learning. Study DSA topic by topic first, then move to System Design, followed by SQL and other practical engineering subjects. Study as time allows; there is no fixed weekly schedule.

## Current position

- Arrays & Hashing: marked complete in the repo (24 problems).
- Linked Lists: marked complete in the repo (15 problems).
- Stack & Queue: complete for the current problem set; 30 unique problems are recorded, plus one alternate solution and a boundary-reference file.
- Binary Search: complete for the current problem set; 26 problems are recorded (plus 2 reference helpers) covering 1D bounds, rotated arrays, structural predicates, integer and continuous (`eps`) answer-space search, two-array partitions, and 2D matrix searches.
- Active topic: **05 — Trees** (in progress — Stage 1 core, Stage 2 & Stage 3 complete: 19 problem files across #1–#18 + 1 multi-traversal helper recorded in [DSA/05-Trees/README.md](DSA/05-Trees/README.md), starting from zero prior tree background; Morris $O(1)$ traversal (`Striver L37`) deferred to Stage 4 before *Flatten Binary Tree to Linked List*).
- Trees Stage 1 revisit points: independently explain `O(H)` DFS stack space vs `O(W)` BFS queue space, why `ArrayDeque.add()` vs `push()` breaks 2-stack postorder, why `temp == stack.peek().right` / `prev` detects right-subtree completion, and why inorder swapping breaks *Invert Binary Tree*.
- Trees Stage 2 revisit points: consistently distinguish `O(n)` DFS time vs `O(H)` DFS call-stack space vs `O(W)` BFS queue space, explain why *Maximum Path Sum* starts `maxSum` at `Integer.MIN_VALUE` and clamps child gains to `0` while keeping `node.val` unclamped, and derive `O(n * m)` worst-case time for *Subtree of Another Tree*.
- Trees Stage 3 revisit points: keep `ArrayDeque` `addFirst`/`removeFirst`/`addLast`/`removeLast` explicit (avoid `push()` with `removeFirst()`), explain why *Boundary Traversal* starts left/right walks at `root.left`/`root.right` and adds non-leaf `root` once, contrast `TreeMap` `O(n log C)` vs `HashMap + [minCol, maxCol]` `O(n)` time and `O(W + C)` space (*Top* `putIfAbsent` vs *Bottom* `put`), derive `O(n log n)` for *Vertical Order*, and compare `O(H)` DFS vs `O(W)` BFS space on *Right/Left Side View*.
- Stack & Queue revisit points: independently explain duplicate tie handling in boundary contributions, why monotonic deque candidates can be discarded, and the difference between fixed-size expiry and variable-window shrinking.
- Binary Search revisit points: independently explain continuous `double` search with `eps` (`Gas Station`), clamped bounds and `(n1 + n2 + 1) / 2` left-half sizing (`Median` / `K-th Element`), and why value-range search lands on an actual matrix value (`Median in a row-wise sorted Matrix`).
- These records describe practice and learner-reported experience, not independently verified mastery.
- Active topic journal (read top ~30–40 lines only): [DSA/05-Trees/LEARNING-JOURNAL.md](DSA/05-Trees/LEARNING-JOURNAL.md)
- Central journal index (use only when switching topics): [LEARNING-JOURNAL.md](LEARNING-JOURNAL.md)

## Next step

Start the next session directly with **05 — Trees, Stage 4 (Paths, Ancestors, Distance & Tree Construction) — Problem #19: [Path Sum](https://leetcode.com/problems/path-sum/), [Path Sum II](https://leetcode.com/problems/path-sum-ii/) & [Root to Leaf Paths](https://www.geeksforgeeks.org/problems/root-to-leaf-paths/1)** (`Striver L26` + classic), practicing root-to-leaf recursion and backtracking path lists. Revisit Morris $O(1)$ traversal (`Striver L37`) in Stage 4 right before *Flatten Binary Tree to Linked List*. Periodically re-solve representative Binary Search and Stack & Queue problems from fresh prompts.

## Later sequence

After completing the DSA topic sequence, begin System Design. Then study SQL and other useful SDE foundations such as Java, backend engineering, distributed systems, cloud, testing, and software delivery. Adjust the sequence as goals and interests develop.

## Continuity

Update this file only with learner-reviewed information. Keep it short: current topic, demonstrated evidence, items to revisit, open questions, and the next step. The learner studies at a flexible pace.
