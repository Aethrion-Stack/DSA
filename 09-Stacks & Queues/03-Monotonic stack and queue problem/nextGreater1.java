import java.util.HashMap;
import java.util.Map;
import java.util.Stack;

class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        Map<Integer, Integer> nextGreaterMap = new HashMap<>();
        Stack<Integer> stack = new Stack<>();
        
        // Traverse nums2 from left to right to find the next greater elements
        for (int num : nums2) {
            // Pop elements from stack that are less than or equal to current number
            while (!stack.isEmpty() && stack.peek() < num) {
                // The number at the top of the stack has found its next greater element
                nextGreaterMap.put(stack.pop(), num); // Pop and put it in the map
            }
            // Push the current number onto the stack
            stack.push(num);
        }
        
        // Prepare the result for nums1
        int[] result = new int[nums1.length];
        for (int i = 0; i < nums1.length; i++) {
            // Get the next greater element from the map for the current element of nums1
            result[i] = nextGreaterMap.getOrDefault(nums1[i], -1);
        }
        
        return result;
    }
    
    public static void main(String[] args) {
        // Example input
        int[] nums1 = {4, 1, 2};
        int[] nums2 = {1, 3, 4, 2};
        
        // Create Solution object and call nextGreaterElement function
        Solution solution = new Solution();
        int[] result = solution.nextGreaterElement(nums1, nums2);
        
        // Print the result
        System.out.print("The next greater elements are: ");
        for (int res : result) {
            System.out.print(res + " ");
        }
    }
}
