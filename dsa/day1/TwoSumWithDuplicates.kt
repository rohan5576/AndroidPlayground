/**
 * ============================================================================
 * Topic: Two Sum with Duplicates using Two Pointers (Return All Unique Pairs)
 * ============================================================================
 *
 * 1. PROBLEM STATEMENT:
 *    - Given an integer array `nums` (which may contain duplicate numbers) and a
 *      `target`, return all UNIQUE pairs `[a, b]` such that `a + b == target`.
 *    - Example: nums = [1, 1, 2, 2, 3, 4, 4], target = 5
 *      Output: [[1, 4], [2, 3]]  (No duplicate pairs like [1, 4] twice!)
 *
 * 2. WHY DUPLICATES HAPPEN & HOW TO SKIP THEM:
 *    - Step 1: Sort the array (`nums.sort()`). Sorting places identical elements
 *      right next to each other (e.g., [1, 1, 2, 2, 3, 4, 4]).
 *    - Step 2: When `nums[left] + nums[right] == target`:
 *        a) Add `[nums[left], nums[right]]` to `result`.
 *        b) Move both pointers inward: `left++` and `right--`.
 *        c) Skip consecutive identical values using `while` loops:
 *           - `while (left < right && nums[left] == nums[left - 1]) left++`
 *           - `while (left < right && nums[right] == nums[right + 1]) right--`
 *
 * 3. DRY RUN:
 *    - Sorted Input: [1, 1, 2, 2, 3, 4, 4], target = 5
 *    - Iteration 1: left = 0 (1), right = 6 (4) -> 1 + 4 == 5 (Match!)
 *        -> result.add([1, 4])
 *        -> left++ (index 1, value 1), right-- (index 5, value 4)
 *        -> Skip duplicates:
 *           nums[1] == nums[0] (1 == 1) -> left becomes 2 (value 2)
 *           nums[5] == nums[6] (4 == 4) -> right becomes 4 (value 3)
 *    - Iteration 2: left = 2 (2), right = 4 (3) -> 2 + 3 == 5 (Match!)
 *        -> result.add([2, 3])
 *        -> left++ (index 3, value 2), right-- (index 3, value 2)
 *        -> Loop ends because `left < right` (3 < 3) is false.
 *    - Final Output: [[1, 4], [2, 3]]
 *
 * 4. COMPLEXITY:
 *    - Time Complexity: O(N log N) due to sorting; the two-pointer scan is O(N).
 *    - Auxiliary Space Complexity: O(1) extra space (excluding output list).
 * ============================================================================
 */

fun main() {
    val nums = intArrayOf(4, 1, 2, 1, 4, 3, 2, 2, 3)
    val target = 5

    val pairs = twoSumUniquePairs(nums, target)
    println("Unique pairs summing to $target: ${pairs.map { it.toList() }}")
    // Output: [[1, 4], [2, 3]]
}

/**
 * Returns all unique value pairs that sum up to `target`.
 */
fun twoSumUniquePairs(nums: IntArray, target: Int): List<IntArray> {
    val result = mutableListOf<IntArray>()
    nums.sort() // O(N log N) - puts duplicates adjacent to each other

    var left = 0
    var right = nums.lastIndex

    while (left < right) {
        val sum = nums[left] + nums[right]

        when {
            sum == target -> {
                result.add(intArrayOf(nums[left], nums[right]))
                left++
                right--

                // Skip duplicate values on the left side
                while (left < right && nums[left] == nums[left - 1]) {
                    left++
                }

                // Skip duplicate values on the right side
                while (left < right && nums[right] == nums[right + 1]) {
                    right--
                }
            }
            sum < target -> left++
            else -> right--
        }
    }

    return result
}
