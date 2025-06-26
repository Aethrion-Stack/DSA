// import java.util.Arrays;
// import java.util.Stack;

// class Solution2 {
//     public int[] nextGreaterElements(int[] nums) {
//         int n = nums.length;
//         int[] result = new int[n];
//         Stack<Integer> stack = new Stack<>();

//         // Traverse the array twice (circular behavior)
//         for (int i = 2 * n - 1; i >= 0; i--) {
//             while (!stack.isEmpty() && stack.peek() <= nums[i % n]) {
//                 stack.pop();
//             }

//             // If the index is within bounds, store the next greater element
//             if (i < n) {
//                 result[i] = stack.isEmpty() ? -1 : stack.peek();
//             }

//             // Push the current element onto the stack
//             stack.push(nums[i % n]);
//         }

//         return result;
//     }

//     public static void main(String[] args) {
//         // Test the solution
//         Solution2 solution = new Solution2();
//         int[] nums = {4, 5, 2, 10, 8};
//         int[] result = solution.nextGreaterElements(nums);

//         // Print the result
//         System.out.println("Next Greater Elements: " + Arrays.toString(result));
//     }
// }

import java.util.Arrays;
import java.util.Stack;

class Solution2 {
    public int[] nextGreater2(int[] nums) {
       
    }

    public static void main(String[] args) {
        // Test the solution
        Solution2 solution = new Solution2();
        int[] nums = {4, 5, 2, 10, 8};
        int[] result = solution.nextGreater2(nums);

        // Print the result
        System.out.println("Next Greater Elements: " + Arrays.toString(result));
    }
}
