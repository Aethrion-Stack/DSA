// ✅ Approach:
// - We use the concept of prefix sum to track the running total at each index.
// - If the prefix sum becomes 0, the subarray from the start has zero sum.
// - If a prefix sum repeats, it means the elements between the previous index and the current index have a sum of 0.
// - Use a HashMap to store the first occurrence of each prefix sum.
// - Calculate and update the max length of such subarrays accordingly.

import java.util.HashMap;
import java.util.Map;
// TC O(n)
class Solution {
    public int maxLen(int[] nums) {
        // Map to store (prefixSum -> first index where it occurred)
        Map<Integer, Integer> prefixSum = new HashMap<>();

        int n = nums.length;
        int maxLength = 0; // Stores the length of the longest subarray with sum 0
        int total = 0;     // Running prefix sum

        for (int i = 0; i < n; i++) {
            total += nums[i]; // Update prefix sum

            // Case 1: If total is 0, then subarray from 0 to i has sum 0
            if (total == 0) {
                maxLength = i + 1; // Update maxLength
            }

            // Case 2: If this prefix sum was seen before
            if (prefixSum.containsKey(total)) {
                // Get the previous index where the same sum occurred
                int prevIndex = prefixSum.get(total);
                // Calculate the length of subarray with sum 0
                // prevIndex - i + 1,  will give a negative or incorrect length of the subarray.
                maxLength = Math.max(maxLength, i - prevIndex);  
            } else {
                // Store the first occurrence of this total
                prefixSum.put(total, i);
            }
        }

        return maxLength; // Return the maximum length found
    }
}


public class zeroSumSubarray {
    public static void main(String[] args) {
        Solution sol = new Solution();
        int arr[] = {9, -3, 3, -1, 6, -5};
        int result = sol.maxLen(arr);
        System.out.println("The maximum length of subarray with sum 0 is: " + result);
    }
}




    // BRUTE-FORCE APPROACH
// class Solution {
//     public int maxLen(int arr[]) {
//         int n = arr.length;
//         int max = 0;

//         // Iterate over each possible starting index
//         for (int i = 0; i < n; i++) {
//             int sum = 0;
            
//             // Calculate the sum for subarrays starting from index i
//             for (int j = i; j < n; j++) {
//                 sum += arr[j];
                
//                 // If the sum is zero, check the length of the subarray
//                 if (sum == 0) {
//                     max = Math.max(max, j - i + 1);
//                 }
//             }
//         }
        
//         return max;
//     }
// }

// public class zeroSumSubarray {
//     public static void main(String[] args) {
//         Solution sol = new Solution();
//         int arr[] = {9, -3, 3, -1, 6, -5};
//         int result = sol.maxLen(arr);
//         System.out.println("The maximum length of subarray with sum 0 is: " + result);
//     }
// }
