 
/* This code is correct */

// Optimal Approach
class Solution {
    public int maxProduct(int[] nums) {
        int n = nums.length;
        int prefix = 1,suffix = 1;
        int max = Integer.MIN_VALUE;

        for (int i = 0; i < nums.length; i++) {
            
            if (prefix == 0) prefix =1;
            if (suffix == 0) suffix =1;

            prefix =prefix * nums[i];
            suffix =suffix * nums[n-i-1];

            max = Math.max(max, Math.max(prefix,suffix));
        }
        return max;
    }
}

public class maxProduct{
    public static void main(String[] args) {
        Solution sol = new Solution();
         int[] nums = {1, 2, -3, 0, -5};
         int answer = sol.maxProduct(nums);
         System.out.println("The maximum product subarray is: " + answer);
    }
}


// Optimal Approach 2 (Using Kadane's Algo)
/* 
class Solution {
    public int maxProduct(int[] nums) {
        int prod1 = nums[0], prod2 = nums[0], result = nums[0];
        
        // Iterate through the array starting from the second element
        for (int i = 1; i < nums.length; i++) {
            int temp = Math.max(nums[i], Math.max(prod1 * nums[i], prod2 * nums[i]));
            prod2 = Math.min(nums[i], Math.min(prod1 * nums[i], prod2 * nums[i]));
            prod1 = temp;
            
            result = Math.max(result, prod1);
        }
        
        return result;
    }

    public static void main(String[] args) {
        Solution solution = new Solution();
        int[] nums = {1, 2, -3, 0, -4, -5};
        int answer = solution.maxProduct(nums);
        System.out.println("The maximum product subarray is: " + answer);
    }
}

*/





   //  Better Approach
// class Solution {
//     public int maxProduct(int[] nums) {
//         int result = nums[0];
//         for (int i = 0; i < nums.length - 1; i++) {
//             int p = nums[i];
//             for (int j = i + 1; j < nums.length; j++) {
//                 result = Math.max(result, p);
//                 p *= nums[j];
//             }
//             result = Math.max(result, p);
//         }
//         return result;
//     }
//  
//     public static void main(String[] args) {
//         Solution solution = new Solution();
//         int[] nums = {1, 2, -3, 0, -4, -5};
//         int answer = solution.maxProduct(nums);
//         System.out.println("The maximum product subarray is: " + answer);
//     }
// }
