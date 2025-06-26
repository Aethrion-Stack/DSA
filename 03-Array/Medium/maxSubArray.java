      /* This is Correct Code Implemented by Me */


     // Optimal Approach (Kadane's Algorithm)
     // TC 1ms
class Solution {
    public int maxSubArray(int[] nums) {
        int n = nums.length;

        // maxSum stores the maximum subarray sum found so far
        int maxSum = Integer.MIN_VALUE;

        // sum stores the current running subarray sum
        int sum = 0;

        for (int i = 0; i < n; i++) {
            sum += nums[i]; // Add current element to running sum

            // Update maxSum if current sum is greater
            maxSum = Math.max(sum, maxSum);

            // If running sum becomes negative, reset it to 0
            // (because a negative sum will reduce the value of any future subarray)
            if (sum < 0) {
                sum = 0;
            }
        }
/* // If the maximum sum is still negative, return 0 instead
        return (maxSum < 0) ? 0 : maxSum; // if they hv asked to not return -ve number
        */ 
        return maxSum; // Return the largest subarray sum found
    }
}




/* 
      //   Brute-Force Approach

class Solution {
    public int maxSubArray(int[] nums) {
        int n = nums.length;
        int maxSum = Integer.MIN_VALUE; // maximum sum

        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {
                // subarray = arr[i.....j]
                int sum = 0;

                //add all the elements of subarray:
                for (int k = i; k <= j; k++) {
                    sum += nums[k];
                }

                maxSum = Math.max(maxSum, sum);
            }
        }

        return maxSum;
    }
}
public class maxSubArray {
    public static void main(String[] args) {
        Solution sol = new Solution();
        int[] arr = { -2, 1, -3, 4, -1, 2, 1, -5, 4};
        //int n = arr.length;
      int maxArray =  sol.maxSubArray(arr);
        System.out.println("The maximum subarray sum is: " + maxArray);

    }
}





/*
 * 
    // Better Approach
    
import java.util.*;

public class tUf {
    public static int maxSubarraySum(int[] arr, int n) {
        int maxi = Integer.MIN_VALUE; // maximum sum

        for (int i = 0; i < n; i++) {
            int sum = 0;
            for (int j = i; j < n; j++) {
                // current subarray = arr[i.....j]

                //add the current element arr[j]
                // to the sum i.e. sum of arr[i...j-1]
                sum += arr[j];

                maxi = Math.max(maxi, sum); // getting the maximum
            }
        }

        return maxi;
    }

    public static void main(String args[]) {
        int[] arr = { -2, 1, -3, 4, -1, 2, 1, -5, 4};
        int n = arr.length;
        int maxSum = maxSubarraySum(arr, n);
        System.out.println("The maximum subarray sum is: " + maxSum);

    }

}



 */