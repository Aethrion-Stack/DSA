 
/* This code is correct */

// Optimal Approach (TC O(n) , 0ms)
class Solution {
    public int maxProduct(int[] nums) {
        int n = nums.length;

        // Initialize maxProduct with the first element of the array
        int maxProduct = nums[0];
        
        int product = 1; // Initialize product for forward traversal

        // Forward pass: Traverse left to right
        for (int i = 0; i < n; i++) {
            product *= nums[i]; // Multiply running product with current element
            maxProduct = Math.max(maxProduct, product); // Update max product if needed

            // If product becomes zero, reset to 1
            // This is because multiplying with zero breaks the subarray
            if (product == 0) product = 1;
        }

        // Reset product for backward pass
        product = 1;

        // Backward pass: Traverse right to left
        // This handles cases where large product subarray is formed from the end
        for (int i = n - 1; i >= 0; i--) {
            product *= nums[i]; // Multiply running product
            maxProduct = Math.max(maxProduct, product); // Update max product if needed

            // Reset product to 1 if zero encountered
            if (product == 0) product = 1;
        }

        // Return the maximum product found
        return maxProduct;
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
