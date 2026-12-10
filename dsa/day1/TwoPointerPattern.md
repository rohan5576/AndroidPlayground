# Day 1: Two Pointers Pattern

## 1. How to Identify a Two-Pointer Problem (~90% of cases)
Look for these signals in the problem statement:
- **Data Structures:** Arrays, `ArrayList`, `String`, or `LinkedList`.
- **Input State:** Can be **sorted** or **unsorted** (if unsorted, check if sorting first makes sense).
- **Core Operations:**
  - Merging two sorted structures.
  - Removing duplicates in-place.
  - Rearranging elements (e.g., moving zeroes, partitioning).
  - Finding or returning **pairs**, **triplets**, or **quadruplets** that meet a target condition.

---

## 2. Key Rules & Trade-offs

### Rule 1: Returning Values vs. Returning Indices (Two Sum Example)
- **Return the numbers/values:** Sort the array (`O(N log N)`) and apply Two Pointers (`O(N)`) to achieve `O(1)` auxiliary space.
- **Return the original indices:** **Do not sort**, as sorting destroys the original index positions. Use a `HashMap` instead (`O(N)` time, `O(N)` space). *(Note: You could pair each value with its original index before sorting, though a `HashMap` is cleaner and faster).*

### Rule 2: Sorting + Two Pointers Time Complexity
- Sorting an unsorted array takes **`O(N log N)`** time, and the two-pointer scan takes **`O(N)`** time.
- Overall complexity: **`O(N log N)`**. This is optimal for problems like **3Sum** (Triplets) and **4Sum** (Quadruplets), where sorting simplifies duplicate skipping and pointer movement without needing extra hash tables.

---

## 3. Common Pointer Movements
1. **Opposite Ends (Converging):** `left = 0`, `right = n - 1` → Used for Two Sum (sorted), Palindromes, Container With Most Water.
2. **Same Direction (Fast & Slow):** `slow = 0`, `fast = 0` → Used for removing duplicates in-place, LinkedList cycle detection, partitioning.
