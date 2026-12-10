fun main() {
    val nums = intArrayOf(1, 5, 2, 4, 1, 5, 3, 3)
    val target = 6

    println("Two Sum Pairs (Values): ${twoSum(target, nums.clone()).map { it.toList() }}")
    println("Two Sum Pairs (Indices): ${withoutSortIndex(target, nums).map { it.toList() }}")
}

/**
 * 1. Returns all unique pairs of VALUES that sum to target.
 * Uses Sorting + Two Pointers | Time: O(N log N) | Space: O(1) auxiliary
 */
fun twoSum(target: Int, arrayList: IntArray): List<IntArray> {
    val result = mutableListOf<IntArray>()
    arrayList.sort() // Required for Two Pointers

    var i = 0
    var j = arrayList.size - 1

    while (i < j) {
        val sum = arrayList[i] + arrayList[j]

        when {
            sum == target -> {
                result.add(intArrayOf(arrayList[i], arrayList[j]))
                i++
                j--
            }
            sum < target -> i++
            else -> j--
        }
    }
    return result
}

/**
 * 2. Returns pairs of ORIGINAL INDICES without sorting.
 * Uses HashMap | Time: O(N) | Space: O(N)
 */
fun withoutSortIndex(target: Int, arrayList: IntArray): List<IntArray> {
    val result = mutableListOf<IntArray>()
    val map = mutableMapOf<Int, Int>() // value -> index

    for (i in arrayList.indices) {
        val diff = target - arrayList[i]

        if (map.containsKey(diff)) {
            result.add(intArrayOf(map[diff]!!, i))
        }

        map[arrayList[i]] = i
    }
    return result
}
