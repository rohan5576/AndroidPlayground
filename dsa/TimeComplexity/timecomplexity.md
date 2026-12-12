# Understanding Time Complexity (Big O Notation)

## 1. What is Time Complexity?
**Time Complexity** describes how the execution time of an algorithm grows when the input size increases.

In simple words:
> Time Complexity tells us how much more work our program needs to do when we give it more data.

For example, suppose we have an array:
```kotlin
val numbers = intArrayOf(10, 20, 30, 40, 50)
```
Here, the input size is `5`. We represent input size using `n`:
- If the array contains `5` elements → `n = 5`
- If the array contains `100` elements → `n = 100`
- If the array contains `1,000` elements → `n = 1000`

We use **Big O notation** to describe how the number of operations grows as `n` increases.

---

## 2. Why Do We Need Big O?
Imagine we have two solutions for searching an element in an array:
- **Approach 1:** Check every element one by one.
- **Approach 2:** Use an algorithm that reduces the search area by half every time.

Both solutions might work correctly, but they do not perform the same amount of work. When the input contains `10` elements, both might be fast. When the input contains `1 million` elements, their performance can be very different. **Big O helps us understand which algorithm scales better.**

---

## 3. Different Types of Time Complexity
The most commonly discussed complexities are:

| Big O | Name | Meaning |
| :--- | :--- | :--- |
| **`O(1)`** | Constant | Work does not depend on input size |
| **`O(log n)`** | Logarithmic | Input/search area is reduced repeatedly |
| **`O(n)`** | Linear | Work grows proportionally with input size |
| **`O(n log n)`** | Linearithmic | Linear work across logarithmic levels |
| **`O(n²)`** | Quadratic | Work grows approximately as `n` multiplied by `n` |
| **`O(2ⁿ)`** | Exponential | Work approximately doubles with each additional input |

Let's understand each one with Kotlin programs.

---

## 4. `O(1)` - Constant Time Complexity

### What is `O(1)`?
`O(1)` means the number of operations remains constant regardless of how many elements are present in the input. It does **NOT** mean that the program takes exactly one second or performs literally one machine instruction—it means the amount of work does not grow with `n`.

### Example 1: Adding Two Numbers
```kotlin
fun addNumbers(a: Int, b: Int): Int {
    return a + b
}
```
Whether we pass `2` and `3`, `100` and `200`, or `100000` and `200000`, the function performs the same basic addition operation. The amount of work is independent of the input size.
- **Time Complexity:** `O(1)`

### Example 2: Accessing an Array Element
```kotlin
fun getElement(numbers: IntArray): Int {
    return numbers[0]
}
```
Suppose we have:
```kotlin
val numbers = intArrayOf(10, 20, 30, 40, 50)
```
The program directly accesses index `0`. It does not check index `1`, index `2`, index `3`, and so on. Even when the array contains `1 million` elements, accessing a particular index takes constant time.
- **Time Complexity:** `O(1)`

### Why is a simple operation `O(1)`?
Because the number of operations does not depend on `n`:
- Addition of two integers
- Multiplication of two integers
- Accessing an array element by index
- Assigning a variable
- Comparing two values

> **Important:** An operation such as adding two fixed-width integers is treated as `O(1)` in normal DSA analysis.

---

## 5. `O(n)` - Linear Time Complexity

### What is `O(n)`?
`O(n)` means the number of operations grows proportionally with the input size. If the input size doubles, the amount of work approximately doubles.

### Example 1: Using One For Loop
```kotlin
fun printNumbers(n: Int) {
    for (i in 0 until n) {
        println(i)
    }
}
```
Suppose `n = 5`. The loop runs `0`, `1`, `2`, `3`, `4` (Total iterations = `5`).

| Input (`n`) | Loop Iterations |
| :--- | :--- |
| `5` | `5` |
| `10` | `10` |
| `100` | `100` |
| `1000` | `1000` |

- **Time Complexity:** `O(n)`

### Example 2: Finding the Maximum Number
```kotlin
fun findMax(numbers: IntArray): Int {
    var max = numbers[0]

    for (i in numbers.indices) {
        if (numbers[i] > max) {
            max = numbers[i]
        }
    }

    return max
}
```
The program checks every element to find the maximum value. If the array contains `5` elements, it checks `5` elements; if it contains `1000` elements, it checks `1000` elements.
- **Time Complexity:** `O(n)`

---

## 6. `O(n²)` - Quadratic Time Complexity

### What is `O(n²)`?
`O(n²)` means the amount of work grows approximately as `n × n`. This commonly happens when we have two nested loops, and both loops depend on the input size.

### Example: Two Nested For Loops
```kotlin
fun printPairs(n: Int) {
    for (i in 0 until n) {
        for (j in 0 until n) {
            println("$i $j")
        }
    }
}
```
Suppose `n = 3`:
- **First loop iteration (`i = 0`):** `(0, 0)`, `(0, 1)`, `(0, 2)` → `3` iterations
- **Second loop iteration (`i = 1`):** `(1, 0)`, `(1, 1)`, `(1, 2)` → `3` iterations
- **Third loop iteration (`i = 2`):** `(2, 0)`, `(2, 1)`, `(2, 2)` → `3` iterations

Total operations: `3 + 3 + 3 = 9` (`n × n = 3 × 3 = 9`).

| Input (`n`) | Total Iterations (`n × n`) |
| :--- | :--- |
| `3` | `9` |
| `5` | `25` |
| `10` | `100` |
| `100` | `10,000` |
| `1000` | `1,000,000` |

- **Time Complexity:** `O(n²)`

### Important: Are Two For Loops Always `O(n²)`?
**No!** Consider this program:
```kotlin
fun printNumbers(n: Int) {
    for (i in 0 until n) {
        println(i)
    }

    for (j in 0 until n) {
        println(j)
    }
}
```
Here, both loops execute one after another: `n + n = 2n`. Since we remove constant multipliers in Big O notation, `O(2n) = O(n)`.
- **Time Complexity:** `O(n)`

**Interview Rule of Thumb:**
- **Two separate loops:** Usually `O(n)`
- **Two nested loops:** Usually `O(n²)` (when both iterate `n` times)
- **Three nested loops:** Usually `O(n³)` (when all three iterate `n` times)

### Another Case: Nested Loop with Constant Iterations
```kotlin
fun printValues(n: Int) {
    for (i in 0 until n) {
        for (j in 0 until 5) {
            println("$i $j")
        }
    }
}
```
- Outer loop = `n` times
- Inner loop = `5` times
- Total = `n × 5 = 5n` → **`O(n)`**

> Don't blindly count loops—always check how many times each loop actually runs.

---

## 7. `O(log n)` - Logarithmic Time Complexity

### What is `O(log n)`?
`O(log n)` means the search space or input size is repeatedly reduced by a constant factor, commonly half. A classic example is **Binary Search**.

### Example: Binary Search
Suppose we have a sorted array and want to find `70`:
```kotlin
val numbers = intArrayOf(10, 20, 30, 40, 50, 60, 70, 80)
```
Instead of checking every element, Binary Search checks the middle element and removes half of the remaining search area:
1. **Initial array:** `10 20 30 40 50 60 70 80` → Middle = `40` (`70 > 40`, search right half)
2. **Remaining:** `50 60 70 80` → Middle = `60` (`70 > 60`, search right half)
3. **Remaining:** `70 80` → Middle = `70` (**Element found!**)

Instead of checking all `8` elements, we found the value in `3` steps.

### Kotlin Program
```kotlin
fun binarySearch(numbers: IntArray, target: Int): Int {
    var left = 0
    var right = numbers.size - 1

    while (left <= right) {
        val mid = left + (right - left) / 2

        when {
            numbers[mid] == target -> return mid
            numbers[mid] < target -> left = mid + 1
            else -> right = mid - 1
        }
    }

    return -1
}
```
- **Time Complexity:** `O(log n)`
- **Important:** Binary Search requires **sorted** data.

**Why `O(log n)`?**
Because the input is divided approximately in half at every step. For `n = 16`: `16 → 8 → 4 → 2 → 1` (`4` reductions, and `log₂(16) = 4`).

---

## 8. `O(n log n)` - Linearithmic Time Complexity

### What is `O(n log n)`?
This complexity commonly appears in efficient comparison-based sorting algorithms such as **Merge Sort**, **Heap Sort**, and **Quick Sort** (average case).

### Example: Merge Sort
Merge Sort uses **Divide and Conquer**:
1. Divide the array into smaller halves.
2. Merge the smaller sorted arrays back together.

For `[8, 4, 6, 2, 7, 3, 1, 5]`:

**Step 1: Divide** (`8 → 4 → 2 → 1`, number of division levels = `log₂(8) = 3`)
```text
[8, 4, 6, 2]     [7, 3, 1, 5]
[8, 4] [6, 2]    [7, 3] [1, 5]
[8] [4] [6] [2]  [7] [3] [1] [5]
```

**Step 2: Merge** (combine in sorted order)
```text
[4, 8] [2, 6] [3, 7] [1, 5]
[2, 4, 6, 8] [1, 3, 5, 7]
[1, 2, 3, 4, 5, 6, 7, 8]
```

### Why `O(n log n)`?
- Work per level = `n`
- Number of levels = `log n`
- Total work = `n × log n` → **`O(n log n)`**

For `n = 8`: `8 × log₂(8) = 8 × 3 = 24` approximate work units.

> **Note:** Not every sorting algorithm is `O(n log n)`. Bubble Sort and Selection Sort are generally `O(n²)`. Counting Sort and Radix Sort use different assumptions and complexity models.

---

## 9. Why Do We Remove Constants in Big O?
Consider three sequential loops:
```kotlin
fun printNumbers(n: Int) {
    for (i in 0 until n) {
        println(i)
    }

    for (j in 0 until n) {
        println(j)
    }

    for (k in 0 until n) {
        println(k)
    }
}
```
Total operations: `n + n + n = 3n` → **`O(n)`**

Big O focuses on how the algorithm scales when the input becomes very large; a constant multiplier does not change the overall growth category:
- `O(100n) = O(n)`
- `O(5n²) = O(n²)`

---

## 10. Why Do We Ignore Smaller Terms?
Consider `n² + n + 10`:
- When `n = 10`: `100 + 10 + 10 = 120`
- When `n = 100`: `10,000 + 100 + 10 = 10,110`

As `n` increases, `n²` dominates while smaller terms become negligible:
- `O(n + 10) = O(n)`
- `O(n² + n) = O(n²)`
- `O(3n² + 5n + 20) = O(n²)`
- `O(n log n + n) = O(n log n)`

---

## 11. Comparison of Different Complexities

| Input `n` | `O(1)` | `O(log₂ n)` | `O(n)` | `O(n log₂ n)` | `O(n²)` |
| :--- | :--- | :--- | :--- | :--- | :--- |
| `10` | `1` | `~3` | `10` | `~33` | `100` |
| `100` | `1` | `~7` | `100` | `~664` | `10,000` |
| `1,000` | `1` | `~10` | `1,000` | `~9,966` | `1,000,000` |

*These are approximate growth values, not actual execution times.*

**Order of growth (fastest to slowest):**
```text
O(1) → O(log n) → O(n) → O(n log n) → O(n²) → O(2ⁿ)
```

---

## 12. Time Complexity vs Space Complexity
- **Time Complexity** tells us how much work an algorithm performs.
- **Space Complexity** tells us how much additional memory an algorithm needs.

### Example 1: `O(1)` Auxiliary Space
```kotlin
fun findMax(numbers: IntArray): Int {
    var max = numbers[0]

    for (number in numbers) {
        if (number > max) {
            max = number
        }
    }

    return max
}
```
Uses only one extra variable (`max`) regardless of array size.
- **Time Complexity:** `O(n)`
- **Auxiliary Space Complexity:** `O(1)`

### Example 2: `O(n)` Auxiliary Space
```kotlin
fun copyArray(numbers: IntArray): IntArray {
    val result = IntArray(numbers.size)

    for (i in numbers.indices) {
        result[i] = numbers[i]
    }

    return result
}
```
The `result` array grows proportionally with the input size.
- **Time Complexity:** `O(n)`
- **Auxiliary Space Complexity:** `O(n)`

> **Note:** Auxiliary space refers to extra working memory excluding the original input. Some problem statements count returned output memory separately.

---

## 13. How to Calculate Time Complexity in Interviews
1. **Identify the input size:** Usually represented by `n`.
2. **Count how many times the main operation executes:** Constant, proportional to `n`, or something else?
3. **Check loops:**
   - One loop running `n` times → `O(n)`
   - Two separate loops running `n` times → `O(n)`
   - Two nested loops running `n` times each → `O(n²)`
   - A loop reducing `n` by half each time → `O(log n)`
4. **Check recursion and algorithms:** Look at how the input is divided and how many recursive calls are made.
5. **Simplify the expression:** Remove constant multipliers and lower-order terms (e.g., `3n² + 5n + 10` → **`O(n²)`**).

---

## 14. Important Interview Questions

**Q1. What is Time Complexity?**
Time Complexity describes how an algorithm's execution work grows as the input size increases.

**Q2. Why is accessing an array element `O(1)`?**
Because the array provides direct indexed access—we do not need to traverse all the elements to access a particular index.

**Q3. Why is a single for loop `O(n)`?**
When the loop executes `n` times, its operations grow proportionally with the input size.

**Q4. Why are two nested loops `O(n²)`?**
Because the outer loop runs `n` times, and for every outer iteration, the inner loop also runs `n` times (`n × n` total operations).

**Q5. Are two separate for loops `O(n²)`?**
No. When both execute `n` times sequentially, total operations are `n + n = 2n`, which simplifies to `O(n)`.

**Q6. Why is Binary Search `O(log n)`?**
Because it reduces the search area by approximately half in each iteration.

**Q7. Why is Merge Sort `O(n log n)`?**
Because it divides the array into `log n` levels, and each level processes approximately `n` elements.

**Q8. Why do we ignore constants in Big O?**
Because Big O focuses on the overall growth rate rather than exact operation counts.

**Q9. Is `O(n²)` always worse than `O(n)`?**
For sufficiently large inputs, `O(n)` generally scales better than `O(n²)`, assuming comparable implementation costs.

**Q10. Can an algorithm have `O(1)` time complexity and `O(n)` space complexity?**
Yes. Creating an array of `n` zeroes with a standard array initializer takes `O(n)` time and `O(n)` space, whereas simply returning a pre-existing array reference takes `O(1)` time while the referenced array occupies `O(n)` memory.

---

## 15. My Key Learnings - Day 02
Today I understood:
- What Big O notation means.
- Why simple operations are `O(1)`.
- Why one loop generally becomes `O(n)`.
- Why nested loops can become `O(n²)`.
- Why two separate loops are still `O(n)`.
- Why Binary Search is `O(log n)`.
- Why efficient comparison-based sorting algorithms commonly use `O(n log n)`.
- Why constants and smaller terms are ignored.
- The difference between Time Complexity and Space Complexity.
