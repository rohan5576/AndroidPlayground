/**
 * ============================================================================
 * Topic: Squares of Sorted Array(s) using Two Pointers
 * ============================================================================
 *
 * 1. CORE IDEA (Why Two Pointers?):
 *    - When an array is sorted and contains negative numbers, squaring elements
 *      breaks the sorted order because negative numbers become positive
 *      (e.g., [-4, -1, 0, 3, 10] -> [16, 1, 0, 9, 100]).
 *    - Brute Force: Square all elements O(N) + Sort O(N log N) = O(N log N).
 *    - Optimal Two Pointers: Since the largest squares will ALWAYS sit at either
 *      the leftmost end (most negative) or rightmost end (largest positive),
 *      we compare both ends and fill the result array from BACK to FRONT in O(N).
 *
 * 2. DRY RUN (Variation 1: [-4, -1, 0, 3, 10]):
 *    - Initial: left = 0 (-4), right = 4 (10), pos = 4, result = [0, 0, 0, 0, 0]
 *    - Step 1: (-4)^2 = 16 vs 10^2 = 100 -> 100 is larger -> result[4] = 100, right--
 *    - Step 2: (-4)^2 = 16 vs  3^2 = 9   -> 16 is larger  -> result[3] = 16,  left++
 *    - Step 3: (-1)^2 = 1  vs  3^2 = 9   -> 9 is larger   -> result[2] = 9,   right--
 *    - Step 4: (-1)^2 = 1  vs  0^2 = 0   -> 1 is larger   -> result[1] = 1,   left++
 *    - Step 5:  0^2   = 0  vs  0^2 = 0   -> 0             -> result[0] = 0,   right--
 *    - Final Output: [0, 1, 9, 16, 100]
 *
 * 3. COMPLEXITY:
 *    - Variation 1 (Single Sorted Array): Time = O(N) | Space = O(N) for output
 *    - Variation 2 (Two Sorted Arrays Merged): Time = O(N + M) | Space = O(N + M)
 * ============================================================================
 */

fun main() {
    // Variation 1: Single Sorted Array (LeetCode 977)
    val nums = intArrayOf(-4, -1, 0, 3, 10)
    println("Single Sorted Array Squares: ${sortedSquares(nums).toList()}")

    // Variation 2: Two Separate Sorted Arrays -> Merged Sorted Squares
    val arr1 = intArrayOf(-5, -2, 3, 8)
    val arr2 = intArrayOf(-3, 0, 4, 6)
    println("Two Sorted Arrays Merged Squares: ${mergeTwoSortedSquares(arr1, arr2).toList()}")
}

/**
 * Variation 1: Squares of a Single Sorted Array (LeetCode 977)
 *
 * How it works:
 * - Place `left` at index 0 and `right` at the last index.
 * - Compare `nums[left]^2` and `nums[right]^2`.
 * - Place the larger square at `result[pos]` (starting from the end) and move that pointer inward.
 */
fun sortedSquares(nums: IntArray): IntArray {
    val n = nums.size
    val result = IntArray(n)

    var left = 0
    var right = n - 1
    var pos = n - 1 // Fill result array from largest to smallest

    while (left <= right) {
        val leftSquare = nums[left] * nums[left]
        val rightSquare = nums[right] * nums[right]

        if (leftSquare > rightSquare) {
            result[pos] = leftSquare
            left++
        } else {
            result[pos] = rightSquare
            right--
        }
        pos--
    }

    return result
}

/**
 * Variation 2: Squares of TWO Sorted Arrays merged into one sorted array
 *
 * How it works:
 * - Step 1: Convert each sorted array into a sorted array of squares in O(N) and O(M).
 * - Step 2: Use the standard Two-Pointer merge technique (`i` for sq1, `j` for sq2)
 *           to combine both sorted squared arrays into one sorted result in O(N + M).
 */
fun mergeTwoSortedSquares(arr1: IntArray, arr2: IntArray): IntArray {
    val sq1 = sortedSquares(arr1)
    val sq2 = sortedSquares(arr2)

    val merged = IntArray(sq1.size + sq2.size)
    var i = 0 // Pointer for sq1
    var j = 0 // Pointer for sq2
    var k = 0 // Pointer for merged result

    // Compare elements from both sorted squared arrays and pick the smaller one
    while (i < sq1.size && j < sq2.size) {
        if (sq1[i] <= sq2[j]) {
            merged[k++] = sq1[i++]
        } else {
            merged[k++] = sq2[j++]
        }
    }

    // Copy any remaining elements from sq1
    while (i < sq1.size) {
        merged[k++] = sq1[i++]
    }

    // Copy any remaining elements from sq2
    while (j < sq2.size) {
        merged[k++] = sq2[j++]
    }

    return merged
}
