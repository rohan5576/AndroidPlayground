
/**
 * Day 2: Merge Two Sorted Arrays Using Two Pointers
 *
 * Problem:
 * Given two sorted integer arrays, merge them into a
 * third array while maintaining ascending order.
 *
 * Approach:
 * 1. Use pointer i for the first array.
 * 2. Use pointer j for the second array.
 * 3. Use pointer k for the result array.
 * 4. Compare current elements and insert the smaller one.
 * 5. Copy remaining elements after one array is exhausted.
 *
 * Time Complexity: O(n + m)
 * Space Complexity: O(n + m)
 */

fun mergeSortedArrays(
    array1: IntArray,
    array2: IntArray
): IntArray {

    // Result array stores all elements from both arrays.
    val result = IntArray(array1.size + array2.size)

    // Initialize pointers.
    var i = 0  // First array pointer
    var j = 0  // Second array pointer
    var k = 0  // Result array pointer

    // Compare elements until either array is exhausted.
    while (i < array1.size && j < array2.size) {

        if (array1[i] <= array2[j]) {

            // Insert smaller element from array1.
            result[k] = array1[i]
            i++

        } else {

            // Insert smaller element from array2.
            result[k] = array2[j]
            j++
        }

        // Move result pointer to next position.
        k++
    }

    // Copy remaining elements from array1.
    while (i < array1.size) {
        result[k] = array1[i]
        i++
        k++
    }

    // Copy remaining elements from array2.
    while (j < array2.size) {
        result[k] = array2[j]
        j++
        k++
    }

    return result
}

fun main() {

    val array1 = intArrayOf(1, 3, 5, 7)
    val array2 = intArrayOf(2, 4, 6, 8)

    val result = mergeSortedArrays(array1, array2)

    println("Array 1: ${array1.contentToString()}")
    println("Array 2: ${array2.contentToString()}")
    println("Merged Array: ${result.contentToString()}")
}

//0utput
//Array 1: [1, 3, 5, 7]
//Array 2: [2, 4, 6, 8]
//Merged Array: [1, 2, 3, 4, 5, 6, 7, 8]
