/**
 * ============================================================================
 * Topic: 3Sum (Triplets Summing to Zero) using Sorting + Two Pointers
 * ============================================================================
 *
 * 1. PROBLEM STATEMENT (LeetCode 15):
 *    - Given an integer array `nums`, return all UNIQUE triplets
 *      `[nums[i], nums[j], nums[k]]` such that `i != j`, `i != k`, `j != k`,
 *      and `nums[i] + nums[j] + nums[k] == 0`.
 *    - Example: nums = [-1, 0, 1, 2, -1, -4]
 *      Output: [[-1, -1, 2], [-1, 0, 1]]
 *
 * 2. CORE IDEA (Reduce 3Sum -> Two Sum):
 *    - Step 1: Sort the array (`nums.sort()`). This takes O(N log N) and groups
 *      duplicate numbers together so we can easily skip them.
 *    - Step 2: Fix the first element `nums[i]` using a loop from `0` to `n - 3`.
 *        - Optimization: Since the array is sorted, if `nums[i] > 0`, no three
 *          numbers from `i` onward can sum to `0` -> `break` early.
 *        - Duplicate Check 1: If `i > 0 && nums[i] == nums[i - 1]`, `continue`
 *          to avoid generating duplicate triplets starting with the same number.
 *    - Step 3: For the remaining subarray `[i + 1 .. lastIndex]`, run standard
 *      Two Pointers (`left = i + 1`, `right = lastIndex`) to find pairs whose
 *      sum equals `-nums[i]` (i.e., `nums[i] + nums[left] + nums[right] == 0`).
 *        - Duplicate Check 2: When a valid triplet is found, advance `left++`
 *          and `right--`, then skip over any adjacent duplicate values.
 *
 * 3. DRY RUN:
 *    - Input: [-1, 0, 1, 2, -1, -4]
 *    - Sorted: [-4, -1, -1, 0, 1, 2]
 *    - i = 0 (nums[0] = -4):
 *        left = 1 (-1), right = 5 (2) -> -4 + (-1) + 2 = -3 < 0 -> left++ ...
 *        No pair sums to +4.
 *    - i = 1 (nums[1] = -1):
 *        left = 2 (-1), right = 5 (2) -> -1 + (-1) + 2 = 0 (Match! Add [-1, -1, 2])
 *        -> left becomes 3 (0), right becomes 4 (1)
 *        -> -1 + 0 + 1 = 0 (Match! Add [-1, 0, 1])
 *        -> left becomes 4, right becomes 3 -> inner loop ends.
 *    - i = 2 (nums[2] = -1):
 *        `nums[2] == nums[1]` (-1 == -1) -> Skip duplicate!
 *    - i = 3 (nums[3] = 0):
 *        left = 4 (1), right = 5 (2) -> 0 + 1 + 2 = 3 > 0 -> right-- -> loop ends.
 *    - Final Output: [[-1, -1, 2], [-1, 0, 1]]
 *
 * 4. COMPLEXITY:
 *    - Time Complexity: O(N^2)
 *      -> Sorting takes O(N log N).
 *      -> Outer loop runs O(N) times, and inner Two-Pointer scan runs O(N)
 *         times per iteration: O(N log N + N^2) = O(N^2).
 *    - Auxiliary Space Complexity: O(1) extra working space (ignoring the
 *      space required for the output list and in-place sorting stack).
 * ============================================================================
 */

fun main() {
    val nums = intArrayOf(-1, 0, 1, 2, -1, -4)
    val triplets = threeSum(nums)
    println("3Sum Unique Triplets: $triplets")
    // Output: [[-1, -1, 2], [-1, 0, 1]]
}

/**
 * Finds all unique triplets in `nums` that sum to zero.
 */
fun threeSum(nums: IntArray): List<List<Int>> {
    val result = mutableListOf<List<Int>>()
    if (nums.size < 3) return result

    nums.sort() // O(N log N)

    for (i in 0 until nums.size - 2) {
        // Early exit: if the smallest fixed number is > 0, sum can never be 0
        if (nums[i] > 0) break

        // Skip duplicate fixed elements to avoid duplicate triplets
        if (i > 0 && nums[i] == nums[i - 1]) continue

        var left = i + 1
        var right = nums.lastIndex

        while (left < right) {
            val sum = nums[i] + nums[left] + nums[right]

            when {
                sum == 0 -> {
                    result.add(listOf(nums[i], nums[left], nums[right]))
                    left++
                    right--

                    // Skip duplicate elements for `left` and `right` pointers
                    while (left < right && nums[left] == nums[left - 1]) {
                        left++
                    }
                    while (left < right && nums[right] == nums[right + 1]) {
                        right--
                    }
                }
                sum < 0 -> left++
                else -> right--
            }
        }
    }

    return result
}
