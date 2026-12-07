# 03 — Stack & Queue

**Status: Complete for the current problem set — 30 problems recorded**

This section practices LIFO and FIFO behavior, queue/deque design, stack-based parsing and simulation, monotonic stacks, and monotonic deques for sliding windows. Re-solve from the prompt before opening an implementation; explain what each structure stores and why items can be removed.

Language-neutral explanations are in the [Stack & Queue notes](notes/README.md). The stages below organize all 30 unique problems in beginner-friendly order (`Sum of Subarray Minimums` has both grouped-minimum and boundary-based implementations).

## Start here

If stacks and queues are new, begin with the [notes index](notes/README.md): it introduces the basic structures, traces small examples, then builds toward monotonic stacks and sliding windows. After that, follow the six stages below—each builds directly on the concepts before it.

## Recommended Beginner Progression

### Stage 1 — Basic Stack Simulation, Cancellation & Parsing
Build core LIFO intuition with character cancellation, path normalization, expression evaluation, collisions, and nested decoding.

| # | Problem | Main pattern to recall | Solution |
|---:|---|---|---|
| 1 | Valid Parentheses | Match the most recent unmatched opener | [View](./ValidParentheses.java) |
| 2 | Removing Stars From a String | Stack-like cancellation of the previous character | [View](./RemovingStarsFromString.java) |
| 3 | Make The String Great | Cancel adjacent case-paired characters | [View](./MakeTheStringGreat.java) |
| 4 | Backspace String Compare | Build and compare the edited strings | [View](./BackspaceStringCompare.java) |
| 5 | Remove All Adjacent Duplicates in String II | Track character groups and counts | [View](./RemoveAllAdjacentDuplicatesInStringII.java) |
| 6 | Simplify Path | Stack of directory components | [View](./SimplifyPath.java) |
| 7 | Evaluate Reverse Polish Notation | Pop right operand, then left operand | [View](./EvaluateReversePolishNotation.java) |
| 8 | Asteroid Collision | Repeatedly resolve opposing top-of-stack collisions | [View](./AsteroidCollision.java) |
| 9 | Decode String | Save nested repeat counts and string prefixes | [View](./DecodeString.java) |

### Stage 2 — Queue & Stack Design
Practice FIFO expiry, circular ring buffers, and simulating stacks and queues with each other.

| # | Problem | Main pattern to recall | Solution |
|---:|---|---|---|
| 10 | Number of Recent Calls | FIFO timestamps in a moving time range | [View](./RecentCounter.java) |
| 11 | Implement Stack using Queues | Rotate a queue to expose the newest item | [View](./MyStack.java) |
| 12 | Implement Queue using Stacks | Two stacks; transfer only when output is empty | [View](./MyQueue.java) |
| 13 | Design Circular Queue | Array indices wrap with modular arithmetic | [View](./MyCircularQueue.java) |

### Stage 3 — Basic Monotonic Stack (Next Greater / Smaller)
Maintain a monotone stack to resolve next or previous greater/smaller queries in $O(n)$ total time.

| # | Problem | Main pattern to recall | Solution |
|---:|---|---|---|
| 14 | Final Prices With a Special Discount in a Shop | Next smaller-or-equal value | [View](./FinalPricesWithSpecialDiscount.java) |
| 15 | Daily Temperatures | Next greater value and distance | [View](./DailyTemperatures.java) |
| 16 | Next Greater Element I | Resolve waiting indices with a monotonic stack | [View](./NextGreaterElementI.java) |
| 17 | Online Stock Span | Previous greater boundary with compressed spans | [View](./StockSpanner.java) |
| 18 | Next Greater Element II | Circular next-greater scan | [View](./NextGreaterElementII.java) |

### Stage 4 — Greedy & Constraint-Based Monotonic Stacks
Combine monotonic stacks with deletion budgets, uniqueness rules, or reverse candidate scans.

| # | Problem | Main pattern to recall | Solution |
|---:|---|---|---|
| 19 | Remove K Digits | Greedy monotonic stack with a deletion budget | [View](./RemoveKDigits.java) |
| 20 | Find the Most Competitive Subsequence | Greedy monotonic subsequence under deletions | [View](./MostCompetitiveSubsequence.java) |
| 21 | Remove Duplicate Letters | Lexicographically smallest unique subsequence | [View](./RemoveDuplicateLetters.java) |
| 22 | Maximum Width Ramp | Dominated starting indices form a candidate stack | [View](./MaximumWidthRamp.java) |
| 23 | 132 Pattern | Right-to-left stack maintains candidate middle values | [View](./Find132Pattern.java) |

### Stage 5 — Monotonic Boundaries, Rectangles & Subarray Contributions
Use previous/next smaller and greater boundaries to measure spans, bounded basins, and contribution sums.

| # | Problem | Main pattern to recall | Solution |
|---:|---|---|---|
| 24 | Largest Rectangle in Histogram | Nearest lower boundaries define width | [View](./LargestRectangleInHistogram.java) |
| 25 | Trapping Rain Water | Monotonic stack identifies bounded basins | [View](./TrappingRainWaterStack.java) |
| 26 | Sum of Subarray Minimums | Group subarrays by ending minimum; alternate boundary method | [Grouped](./SumOfSubarrayMinimums.java) · [Boundaries](./SumOfSubarrayMinimumsByBoundaries.java) |
| 27 | Sum of Subarray Ranges | Maximum contributions minus minimum contributions | [View](./SumOfSubarrayRanges.java) |
| 28 | Maximum Subarray Min-Product | Minimum boundaries plus prefix-sum span | [View](./MaximumSubarrayMinProduct.java) |

### Stage 6 — Monotonic Deques (Sliding Windows)
Track window extrema in $O(1)$ amortized per step using double-ended monotonic queues.

| # | Problem | Main pattern to recall | Solution |
|---:|---|---|---|
| 29 | Sliding Window Maximum | Decreasing deque of candidate indices | [View](./SlidingWindowMaximum.java) |
| 30 | Longest Continuous Subarray With Absolute Diff ≤ Limit | Two monotonic deques and a variable window | [View](./LongestContinuousSubarrayWithAbsoluteDiffLessThanOrEqualToLimit.java) |

The four standalone previous/next boundary helpers are in [MonotonicStackBoundaryReference.java](./MonotonicStackBoundaryReference.java).

## Reasoning checklist

Before coding, answer:

1. What does each stack, queue, or deque entry represent?
2. Which end is used for insertion, inspection, and removal?
3. What invariant does the structure maintain?
4. Why can a popped candidate never be needed again?
5. For a window, when does an index expire and when should `left` move?
6. For equal boundary values, which side keeps ties?
7. What is the amortized cost, and how often can each item enter and leave?

## Revisiting the section

The problem set is recorded; continued practice should focus on deriving the invariant from a fresh prompt and explaining it without relying on a saved implementation. In particular, revisit duplicate tie ownership in contribution counting and distinguish fixed-size window expiry from shrinking a variable-size window.

Use [`../PROBLEMS.md`](../PROBLEMS.md) for canonical problem links, [LEARNING-JOURNAL.md](./LEARNING-JOURNAL.md) for session notes, and the [notes index](notes/README.md) for topic explanations.
