
  // OPtimal Approach
import java.util.HashMap;

class Solution {
    public int maxLen(int A[]) {
        int n = A.length;
        HashMap<Integer, Integer> mpp = new HashMap<>();
        
        int maxi = 0;  // Maximum length of subarray with sum 0
        int sum = 0;   // Cumulative sum
        
        // Iterate through the array
        for (int i = 0; i < n; i++) {
            sum += A[i];
            
            // If sum is zero, update the maximum length
            if (sum == 0) {
                maxi = i + 1;
            } else {
                // Check if sum has been seen before
                if (mpp.containsKey(sum)) {
                    maxi = Math.max(maxi, i - mpp.get(sum));
                } else {
                    // Store the first occurrence of the sum
                    mpp.put(sum, i);
                }
            }
        }
        
        return maxi;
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
