/**
 * GeeksforGeeks: K-th Element of Two Arrays
 * https://www.geeksforgeeks.org/problems/k-th-element-of-two-sorted-array1317/1
 *
 * Problem:
 * Given two sorted integer arrays a (length n1) and b (length n2) and an
 * integer k (1 <= k <= n1 + n2), return the k-th smallest element (1-indexed)
 * of the combined sorted array.
 *
 * Approach:
 * Generalizes the binary-search partition from Median of Two Sorted Arrays.
 * Instead of fixing the left-half size at (n1 + n2 + 1) / 2, we partition the
 * combined elements into a left half of exactly k elements and a right half of
 * the remaining elements. Binary-search how many elements mid1 to take from
 * the shorter array a; the remaining mid2 = k - mid1 elements come from b.
 *
 * Key bounds & invariants:
 * - Swap if length1 > length2 so binary search runs on the shorter array.
 * - Lower bound `low = Math.max(0, k - length2)`:
 *   Even if we take all length2 elements from b, we still need at least
 *   k - length2 elements from a when k > length2. Keeping mid1 >= k - length2
 *   guarantees mid2 = k - mid1 <= length2 stays in bounds.
 * - Upper bound `high = Math.min(k, length1)`:
 *   We cannot take more than k elements into a k-sized left half (nor more
 *   than length1). Keeping mid1 <= k guarantees mid2 = k - mid1 >= 0.
 * - Sentinel boundaries (`Integer.MIN_VALUE` / `Integer.MAX_VALUE`):
 *   Handle empty left sides (mid == 0) and empty right sides (mid == length).
 * - Valid partition (`l1 <= r2 && l2 <= r1`):
 *   Because the left half contains exactly k elements and every element in the
 *   left half <= every element in the right half, the k-th smallest element is
 *   the largest element in the left half: Math.max(l1, l2).
 *
 * Complexity:
 * O(log(min(n1, n2))) time (specifically O(log(min(k, n1) - max(0, k - n2) + 1)));
 * O(1) auxiliary space.
 */
public class KthElementOfTwoArrays {

    public int kthElement(int a[], int b[], int k) {
        int length1 = a.length;
        int length2 = b.length;
        if (length1 > length2) {
            // Search the shorter array for fewer binary-search steps.
            return kthElement(b, a, k);
        }

        // Clamp mid1 so both mid1 in [0, length1] and mid2 = k - mid1 in [0, length2].
        int low = Math.max(0, k - length2);
        int high = Math.min(k, length1);

        while (low <= high) {
            int mid1 = low + (high - low) / 2;
            int mid2 = k - mid1;

            int l1 = mid1 == 0 ? Integer.MIN_VALUE : a[mid1 - 1];
            int r1 = mid1 == length1 ? Integer.MAX_VALUE : a[mid1];

            int l2 = mid2 == 0 ? Integer.MIN_VALUE : b[mid2 - 1];
            int r2 = mid2 == length2 ? Integer.MAX_VALUE : b[mid2];

            if (l1 <= r2 && l2 <= r1) {
                // Left half holds exactly k smallest elements; max(l1, l2) is the k-th.
                return Math.max(l1, l2);
            }

            if (l1 > r2) {
                // Too many (or too large) elements taken from a; shrink mid1.
                high = mid1 - 1;
            } else {
                // l2 > r1: need more elements from a to push b's cut left.
                low = mid1 + 1;
            }
        }

        return 0;
    }
}
