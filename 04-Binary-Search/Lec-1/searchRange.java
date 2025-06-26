
class Solution {

    // Helper function to find the first occurrence of the target
    public int findFirst(int[] nums, int target) {
        int low = 0, high = nums.length - 1;
        int first = -1; // Initialize to -1 in case target is not found
        
        while (low <= high) {
            int mid = low + (high - low) / 2; // Prevent overflow
            if (nums[mid] == target) {
                first = mid; // Store index, but continue to search in the left half
                high = mid - 1;
            } else if (nums[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        
        return first; // Return the index of the first occurrence or -1 if not found
    }

    // Helper function to find the last occurrence of the target
    public int findLast(int[] nums, int target) {
        int low = 0, high = nums.length - 1;
        int last = -1; // Initialize to -1 in case target is not found
        
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (nums[mid] == target) {
                last = mid; // Store index, but continue to search in the right half
                low = mid + 1;
            } else if (nums[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        
        return last; // Return the index of the last occurrence or -1 if not found
    }

    // Main function to find the starting and ending position of the target
    public int[] searchRange(int[] nums, int target) {
        int[] result = new int[2]; // Array to store first and last index
        result[0] = findFirst(nums, target); // Find the first occurrence
        result[1] = findLast(nums, target);  // Find the last occurrence
        
        return result; // Return the result array
    }
}

public class searchRange {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // Example test case
        int[] nums = {1, 2, 2, 2, 3, 4, 5};
        int target = 2;
        
        int[] range = solution.searchRange(nums, target);
        System.out.println("First occurrence of " + target + " is at index: " + range[0]);
        System.out.println("Last occurrence of " + target + " is at index: " + range[1]);
    }
}
