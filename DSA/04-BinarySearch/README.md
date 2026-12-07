# 04 — Binary Search

**Status: In progress — 26 problems recorded**

This section starts with binary search over a sorted 1D array, moves through rotated and structural 1D variants, extends into binary search on an answer space (integer and `double`), and finishes with two-array partitions and 2D matrices.

If binary search is new to you, begin with the [beginner-friendly notes](notes/README.md) and follow the **recommended beginner order** below—each stage builds directly on the patterns before it. Try each problem from its prompt before opening the implementation.

## Recommended Beginner Progression

### Stage 1 — 1D Fundamentals & Bounds
Build the core inclusive `[low, high]` loop invariant, overflow-safe midpoint, and lower/upper-bound templates.

| # | Problem | Main pattern to recall | Solution |
|---:|---|---|---|
| 1 | Binary Search | Inclusive candidate range `[low, high]`; discard half using sorted order | [View](./BinarySearch.java) |
| 2 | Search Insert Position | Lower bound (`>= target`); save a qualifying candidate and continue left | [View](./SearchInsertPosition.java) |
| 3 | Find First and Last Position of Element in Sorted Array | Lower bound for first match; upper bound minus one for last (with absent-target check) | [View](./FindFirstAndLastPosition.java) |

### Stage 2 — Rotated Sorted Arrays
Use sortedness on at least one side of `mid` to eliminate half the array, then handle duplicate endpoints.

| # | Problem | Main pattern to recall | Solution |
|---:|---|---|---|
| 4 | Search in Rotated Sorted Array | Identify the sorted half and check whether `target` falls within its bounds | [View](./SearchInRotatedSortedArray.java) |
| 5 | Search in Rotated Sorted Array II | Shrink equal endpoints (`nums[low] == nums[mid] == nums[high]`) when duplicates hide the sorted half | [View](./SearchInRotatedSortedArrayII.java) |
| 6 | Find Minimum in Rotated Sorted Array | Narrow around the rotation point while tracking minimum candidates | [View](./FindMinimumInRotatedSortedArray.java) |
| 7 | Find Minimum in Rotated Sorted Array II | Update minimum candidate and shrink duplicate endpoints safely | [View](./FindMinimumInRotatedSortedArrayII.java) |

### Stage 3 — 1D Structural & Derived-Predicate Searches
Apply binary search when order comes from pair parity, local slope, or a derived count rather than direct value comparisons.

| # | Problem | Main pattern to recall | Solution |
|---:|---|---|---|
| 8 | Single Element in a Sorted Array | Align `mid` to an even index and use pair-alignment shift around the singleton | [View](./SingleElementInSortedArray.java) |
| 9 | Find Peak Element | Check endpoints first, then follow the rising or falling interior slope | [View](./FindPeakElement.java) |
| 10 | Kth Missing Positive Number | Binary-search the first index where `arr[i] - (i + 1) >= k` and derive `low + k` | [View](./KthMissingPositiveNumber.java) |

### Stage 4 — Binary Search on the Answer
Search a numeric answer space using a monotone feasibility check—ordered from simple arithmetic to greedy checks, Min-of-Max / Max-of-Min, and continuous `double` search.

| # | Problem | Main pattern to recall | Solution |
|---:|---|---|---|
| 11 | Sqrt(x) | Search `[1, x]` for the largest integer with `(long) mid * mid <= x` | [View](./SqrtX.java) |
| 12 | Koko Eating Bananas | First feasible speed over `[1, max(piles)]` using ceiling hours per pile | [View](./KokoEatingBananas.java) |
| 13 | Find the Smallest Divisor Given a Threshold | First divisor over `[1, max(nums)]` whose ceiling-quotient sum fits threshold | [View](./SmallestDivisorGivenAThreshold.java) |
| 14 | Minimum Number of Days to Make m Bouquets | First feasible day counting adjacent bloomed runs (guard `(long) m * k`) | [View](./MinimumNumberOfDaysToMakeMBouquets.java) |
| 15 | Capacity To Ship Packages Within D Days | First feasible capacity over `[max(weights), sum(weights)]` via greedy day packing | [View](./CapacityToShipPackagesWithinDDays.java) |
| 16 | Aggressive Cows (GeeksforGeeks) | Sort stalls; find the **largest** feasible minimum gap via greedy earliest placement (Max-of-Min) | [View](./AggressiveCows.java) |
| 17 | Allocate Minimum Pages (GeeksforGeeks) | Find the **smallest** feasible max page limit using `<= k` contiguous greedy groups (Min-of-Max) | [View](./AllocateMinimumNumberOfPages.java) |
| 18 | Split Array Largest Sum | Same Min-of-Max contiguous partitioning pattern over `[max(nums), sum(nums)]` | [View](./SplitArrayLargestSum.java) |
| 19 | Minimize Max Distance to Gas Station | Continuous `double` binary search (`high - low > eps`, `ceil(gap / d) - 1`) over `[0, maxGap]` | [View](./MinimizeMaxDistanceToGasStation.java) |

### Stage 5 — Two Sorted Arrays & 2D Matrices
Extend binary search to cross-array partition cuts and 2D matrix geometry.

| # | Problem | Main pattern to recall | Solution |
|---:|---|---|---|
| 20 | Median of Two Sorted Arrays | Binary-search the partition cut on the shorter array (`(n1 + n2 + 1) / 2` left-half size); includes merge baselines | [View](./MedianOfTwoSortedArrays.java) |
| 21 | K-th Element of Two Arrays (GeeksforGeeks) | Generalize the two-array partition to size `k` with clamped bounds `[max(0, k - n2), min(k, n1)]` | [View](./KthElementOfTwoArrays.java) |
| 22 | Row with max 1s (GeeksforGeeks) | Lower-bound binary search per sorted row (`row.length - firstOne`) with strict `<` tie-breaking | [View](./RowWithMax1s.java) |
| 23 | Search a 2D Matrix | Flatten globally sorted `m x n` matrix into `[0, m * n - 1]` via `mid / cols` and `mid % cols` | [View](./SearchA2DMatrix.java) |
| 24 | Search a 2D Matrix II | Top-right staircase walk eliminating one row or column per step when rows overlap | [View](./SearchA2DMatrixII.java) |
| 25 | Find a Peak Element II | Binary-search columns via column maximum and horizontal neighbor checks (`mid +/- 1`) | [View](./FindPeakElementII.java) |
| 26 | Median in a row-wise sorted Matrix (GeeksforGeeks) | Binary-search `[minVal, maxVal]` counting elements `<= mid` via per-row upper bound | [View](./MedianInARowWiseSortedMatrix.java) |

## Reference Helpers (Not Counted as Separate Problems)

- [BinarySearchBounds.java](./BinarySearchBounds.java) — Reusable lower-bound and upper-bound reference implementations.
- [RotationCountInRotatedSortedArray.java](./RotationCountInRotatedSortedArray.java) — Rotation-count reference assuming distinct values (see also the [rotation-count note](./notes/rotation-count.md)).

## Reasoning Checklist

1. Is the input (or answer space) ordered/monotone in a way that lets a comparison rule out half of the candidates?
2. What exact range `[low, high]` still contains possible answers?
3. Is the search discrete (`low <= high`, `mid +/- 1`) or continuous (`high - low > eps`, `high = mid` / `low = mid`)?
4. After checking `mid`, are you saving a qualifying candidate or excluding `mid` properly?
5. What does the exit state mean when no exact match is found (or when `low` and `high` converge)?

Use [`../PROBLEMS.md`](../PROBLEMS.md) for the central problem index, [LEARNING-JOURNAL.md](./LEARNING-JOURNAL.md) for dated attempt history, and the [notes index](notes/README.md) for topic explanations.
