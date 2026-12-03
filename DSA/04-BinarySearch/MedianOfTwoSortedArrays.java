/**
 * LeetCode 4: Median of Two Sorted Arrays
 * https://leetcode.com/problems/median-of-two-sorted-arrays/
 *
 * Problem:
 * Given two sorted integer arrays nums1 (length m) and nums2 (length n),
 * return the median of the combined sorted sequence in O(log(m + n)) time.
 *
 * Approaches progressed through (from baseline to optimal):
 * 1. Full merge (`findMedianSortedArrays3rdArray`):
 *    Merge both arrays into a third sorted array of size m + n, then read the
 *    middle element(s). Easy to verify, but uses O(m + n) extra space.
 *    Time: O(m + n), Space: O(m + n).
 *
 * 2. Merge-by-index without extra array (`findMedianSortedArraysWithout3rdArray`):
 *    Walk the same two-pointer merge order while counting the merged index c,
 *    and record only the element(s) at c == totalSize / 2 (and totalSize / 2 - 1
 *    when totalSize is even). Drops the auxiliary array.
 *    Time: O(m + n), Space: O(1).
 *
 * 3. Binary search on partition cut (`findMedianSortedArrays`, optimal):
 *    Partition the combined elements into a left half of size
 *    (n1 + n2 + 1) / 2 and a right half of the remaining elements by binary-
 *    searching how many elements mid1 to take from the shorter array nums1.
 *    Time: O(log(min(m, n))), Space: O(1).
 *
 * Key conditions in the binary-search approach:
 * - Why search the shorter array (`if (n1 > n2)` swap):
 *   Searching [0, n1] where n1 <= n2 minimizes iterations and guarantees that
 *   mid2 = (n1 + n2 + 1) / 2 - mid1 always stays within [0, n2].
 * - Why `+ 1` in `((n1 + n2 + 1) / 2) - mid1`:
 *   When total length is even, left and right halves both get (n1 + n2) / 2
 *   elements. When total length is odd, `+ 1` places the single extra middle
 *   element at the end of the left half so the median is always max(l1, l2).
 *   (Using `- 1` would shrink the left half below half the total elements.)
 * - Sentinel boundaries (`Integer.MIN_VALUE` / `Integer.MAX_VALUE`):
 *   If a cut takes 0 elements from an array's left side (mid == 0), its left
 *   boundary becomes -infinity so it never blocks l <= r. If a cut takes all
 *   elements (mid == n), its right boundary becomes +infinity for the same reason.
 * - Cross-array validity (`l1 <= r2 && l2 <= r1`):
 *   Sortedness already gives l1 <= r1 and l2 <= r2. Checking the two cross
 *   inequalities ensures every left-half element <= every right-half element.
 * - Search direction (`l1 > r2` vs `l2 > r1`):
 *   If l1 > r2, nums1 contributed too many (or too large) elements to the left
 *   half, so move mid1 left (`high = mid1 - 1`). Otherwise l2 > r1, so nums1
 *   needs more elements in the left half (`low = mid1 + 1`).
 */
public class MedianOfTwoSortedArrays {

    /**
     * Optimal O(log(min(m, n))) time, O(1) space binary-search partition.
     */
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int n1 = nums1.length;
        int n2 = nums2.length;
        if (n1 > n2) {
            // Ensure binary search runs on the shorter array so mid2 stays in [0, n2].
            return findMedianSortedArrays(nums2, nums1);
        }

        int low = 0;
        int high = n1; // Cut count in nums1 ranges from 0 (none) to n1 (all).

        while (low <= high) {
            int mid1 = low + (high - low) / 2;
            // Left half holds (n1 + n2 + 1) / 2 elements in total; the rest come from nums2.
            int mid2 = ((n1 + n2 + 1) / 2) - mid1;

            // Boundary values immediately left and right of each cut.
            int l1 = mid1 == 0 ? Integer.MIN_VALUE : nums1[mid1 - 1];
            int r1 = mid1 == n1 ? Integer.MAX_VALUE : nums1[mid1];
            int l2 = mid2 == 0 ? Integer.MIN_VALUE : nums2[mid2 - 1];
            int r2 = mid2 == n2 ? Integer.MAX_VALUE : nums2[mid2];

            if (l1 <= r2 && l2 <= r1) {
                // Valid partition: max of left half <= min of right half.
                if ((n1 + n2) % 2 == 0) {
                    // Cast before addition to prevent int overflow on large values.
                    return ((double) Math.max(l1, l2) + Math.min(r1, r2)) / 2.0;
                }
                return Math.max(l1, l2);
            }

            if (l1 > r2) {
                // nums1's left boundary is too large; take fewer elements from nums1.
                high = mid1 - 1;
            } else {
                // l2 > r1: nums2's left boundary is too large; take more from nums1.
                low = mid1 + 1;
            }
        }

        return 0d;
    }

    /**
     * Space-optimized merge: O(m + n) time, O(1) auxiliary space.
     * Simulates merging while only accumulating the middle index/indices.
     */
    public double findMedianSortedArraysWithout3rdArray(int[] nums1, int[] nums2) {
        int len1 = nums1.length;
        int len2 = nums2.length;
        int totalSize = len1 + len2;
        double median = 0;
        int point1 = 0;
        int point2 = 0;
        int c = 0;

        while (point1 < nums1.length && point2 < nums2.length) {
            int nextVal = nums1[point1] < nums2[point2] ? nums1[point1++] : nums2[point2++];
            // For even lengths, sum both middle indices (totalSize/2 - 1 and totalSize/2).
            if (totalSize % 2 == 0 && c == (totalSize / 2) - 1) {
                median += nextVal;
            }
            if (c == totalSize / 2) {
                median += nextVal;
            }
            c++;
        }

        // Tail loops only read from the single non-exhausted array.
        while (point1 < nums1.length) {
            int nextVal = nums1[point1++];
            if (totalSize % 2 == 0 && c == (totalSize / 2) - 1) {
                median += nextVal;
            }
            if (c == totalSize / 2) {
                median += nextVal;
            }
            c++;
        }

        while (point2 < nums2.length) {
            int nextVal = nums2[point2++];
            if (totalSize % 2 == 0 && c == (totalSize / 2) - 1) {
                median += nextVal;
            }
            if (c == totalSize / 2) {
                median += nextVal;
            }
            c++;
        }

        // Divide by 2 only when totalSize is even (when median holds the sum of two values).
        return totalSize % 2 == 0 ? median / 2 : median;
    }

    /**
     * Baseline full merge: O(m + n) time, O(m + n) space.
     */
    public double findMedianSortedArrays3rdArray(int[] nums1, int[] nums2) {
        int len1 = nums1.length;
        int len2 = nums2.length;
        int totalSize = len1 + len2;
        int[] combinedArray = new int[totalSize];
        int point1 = 0;
        int point2 = 0;
        int c = 0;

        while (point1 < nums1.length && point2 < nums2.length) {
            combinedArray[c++] =
                    nums1[point1] < nums2[point2] ? nums1[point1++] : nums2[point2++];
        }
        while (point1 < nums1.length) {
            combinedArray[c++] = nums1[point1++];
        }
        while (point2 < nums2.length) {
            combinedArray[c++] = nums2[point2++];
        }

        if (totalSize % 2 == 0) {
            return ((double) combinedArray[totalSize / 2] + combinedArray[(totalSize / 2) - 1])
                    / 2.0;
        }
        return combinedArray[totalSize / 2];
    }
}
