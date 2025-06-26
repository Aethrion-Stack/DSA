
/* Correct Code (TC 0ms) */
class Solution {
    public static boolean check(int[] nums) {
        int n = nums.length;
        int count = 0;

        // Loop through each element and compare with the next element (circularly)
        for (int i = 0; i < n; i++) {
            // If current element is greater than the next (with wrap-around), it's a break in order
            // nums[(i + 1) % n] handles circular comparison (last element compared to the first).
            if (nums[i] > nums[(i + 1) % n]) {
                count++; // Count how many times the non-decreasing order breaks
            }
        }

        // A valid rotated sorted array can have at most one such break point
         // Explanation of break count logic:
        // If count == 0 → array is already sorted (no rotation)
        // If count == 1 → array is a rotated sorted array
        // If count > 1 → array is not a sorted array or a valid rotation
        return count <= 1;
    }
}


public class isSorted {
    public static void main(String[] args) {
        int[] nums = {1, 2, 3, 4, 5,19, 6, 7, 8}; // Correct way to initialize the array
        
        boolean result = Solution.check(nums); 
        if (result) {
            System.out.println("The array is sorted.");
        } else {
            System.out.println("The array is not sorted.");
        }
    }
}
