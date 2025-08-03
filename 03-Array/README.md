# 📚 Array Patterns for DSA (with Revision Notes)

This guide outlines all major **patterns in array-based DSA problems**, with:
- 💡 When to use them
- 🧠 How to approach
- ✅ Examples (including LeetCode problems)

Use this for **revision** and **quick pattern recognition** during problem solving.

---

## ✅ 1. Sliding Window
**Use When:** You need to find/optimize values over a subarray (fixed or variable length).

### 🔍 How to Use
- Maintain a moving window (start-end pointers).
- Slide the window while maintaining state (sum, count, etc.).

### 🧠 Tips
- Works best with **positive integers** or constraints that allow fixed window size.
- Two types: Fixed-size and Dynamic-size windows.

### 🔗 Example Problems
- LeetCode 209: Minimum Size Subarray Sum
- Find max average of subarray size `k`

---

## ✅ 2. Two Pointers
**Use When:** Sorted arrays or when you can process from both ends.

### 🔍 How to Use
- Start with pointers at the beginning and end.
- Move pointers based on comparison or condition.

### 🧠 Tips
- Use for merging, reverse, 3Sum, remove duplicates, etc.
- Works well with sorted input.

### 🔗 Example Problems
- LeetCode 167: Two Sum II
- Remove duplicates from sorted array

---

## ✅ 3. Prefix Sum
**Use When:** Subarray or range sum queries or count-based logic.

### 🔍 How to Use
- Compute prefix sum array.
- For range `[i, j]`: sum = prefix[j] - prefix[i-1]

### 🧠 Tips
- Combine with HashMap for variable subarray sum.
- Use for `sum == k` or range queries.

### 🔗 Example Problems
- LeetCode 560: Subarray Sum Equals K
- Equilibrium index

---

## ✅ 4. Hashing / Frequency Map
**Use When:** You need to count, check duplicates, or track occurrences.

### 🔍 How to Use
- Use `HashMap` or `HashSet` to store frequency or seen elements.

### 🧠 Tips
- Helps reduce time from O(n^2) to O(n).
- Works great with complements, frequencies, and uniqueness.

### 🔗 Example Problems
- LeetCode 1: Two Sum
- Majority element

---

## ✅ 5. Sorting + Greedy
**Use When:** You can solve the problem with sorted order + greedy choices.

### 🔍 How to Use
- Sort the array.
- Make local optimal decisions iteratively.

### 🧠 Tips
- Combine with intervals, ratios, deadlines, etc.
- Sort by custom comparators for complex greedy logic.

### 🔗 Example Problems
- LeetCode 56: Merge Intervals
- Activity selection

---

## ✅ 6. Kadane's Algorithm
**Use When:** Find the maximum sum subarray.

### 🔍 How to Use
- Maintain `sum` and reset when negative.
- Keep track of `maxSum`.

### 🧠 Tips
- Single pass, O(n) solution.
- Can be extended to track start-end index.

### 🔗 Example Problems
- LeetCode 53: Maximum Subarray

---

## ✅ 7. Binary Search on Arrays
**Use When:** Input is sorted or rotated sorted.

### 🔍 How to Use
- Use low, high pointers to narrow down the search.
- Midpoint comparisons are key.

### 🧠 Tips
- Modify binary search for conditions (first/last index, peak).

### 🔗 Example Problems
- LeetCode 33: Search in Rotated Sorted Array
- Find peak element

---

## ✅ 8. Monotonic Stack
**Use When:** You need the next/previous greater/smaller element.

### 🔍 How to Use
- Maintain stack of indices while scanning left-to-right.

### 🧠 Tips
- Store indices instead of values.
- Useful for histogram, stock span, etc.

### 🔗 Example Problems
- LeetCode 739: Daily Temperatures
- LeetCode 84: Largest Rectangle in Histogram

---

## ✅ 9. Brute Force → Then Optimize
**Use When:** Start with brute force to understand and then refine.

### 🔍 How to Use
- Begin with O(n^2) or O(n^3) solution.
- Identify overlapping subproblems, caching, or pattern.

### 🔗 Example Problems
- Count subarrays with given sum → use prefix sum

---

## ✅ 10. Dutch National Flag Algorithm
**Use When:** 3-way partitioning based on values (0s, 1s, 2s).

### 🔍 How to Use
- Use three pointers: low, mid, high.
- Swap based on value at mid.

### 🔗 Example Problems
- LeetCode 75: Sort Colors

---

## ✅ 11. Difference Array / Range Updates
**Use When:** You need to apply multiple range updates efficiently.

### 🔍 How to Use
- Use a difference array to mark range changes.
- Final value = prefix sum of diff array.

### 🔗 Example Problems
- Flight booking ranges
- Increment ranges in O(1)

---
## ✅ 12. 🔥 Modified Merge Sort Pattern
**Use When:** Count pairs or relationships across subarrays like inversions, reverse pairs, etc.

### 🔍 How to Use
- Use the merge sort divide-and-conquer framework.
- Count "cross-pairs" during merge step.

### 🧠 Why It's Powerful
- Converts O(n²) brute-force solutions to O(n log n)
- Often used in competitive programming and advanced DSA

### 📌 Use Case Examples:
| Problem | Count Condition | Time |
|--------|----------------|------|
| Inversions | `arr[i] > arr[j] && i < j` | O(n log n) |
| Reverse Pairs | `arr[i] > 2 * arr[j]` | O(n log n) |
| Count smaller after self | Sorted merges | O(n log n) |

### 🔗 Example Problems
- GFG: Count Inversions
- LeetCode 493: Reverse Pairs


## ✅ BONUS: Matrix as 2D Array (Extended Array Logic)
- Spiral traversal  
- Rotate matrix  
- Search in matrix (like binary search row-wise)  
- Flood fill (DFS/BFS)

---

## ✅ Practice Tips
- Identify pattern → Write template → Modify for conditions  
- Keep a cheat sheet of template codes  
- Always dry-run on edge cases!
