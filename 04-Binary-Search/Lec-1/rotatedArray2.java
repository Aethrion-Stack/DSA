

// This problem can also be solved using ArrayList
class Solution {
    public boolean search(int[] nums, int target) {
        int low = 0, high = nums.length - 1;
        
        while (low <= high) {
            int mid = (low + high) / 2;

            // If mid points to the target
            if (nums[mid] == target) return true;

            // Edge case where low, mid, and high are the same
            // (Without using this Edge case 273/286 test cases passed)
            if (nums[low] == nums[mid] && nums[mid] == nums[high]) {
                low++;
                high--;
                continue;
            }

            // If left part is sorted
            if (nums[low] <= nums[mid]) {
                if (nums[low] <= target && target <= nums[mid]) {
                    // Target is in the left part
                    high = mid - 1;
                } else {
                    // Target is in the right part
                    low = mid + 1;
                }
            } else { // If right part is sorted
                if (nums[mid] <= target && target <= nums[high]) {
                    // Target is in the right part
                    low = mid + 1;
                } else {
                    // Target is in the left part
                    high = mid - 1;
                }
            }
        }
        return false; // Target is not present
    }
}
public class rotatedArray2 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        int[] nums = {7, 8, 1, 2, 3, 3, 3, 4, 5, 6};
        int target = 3;
        boolean result = solution.search(nums, target);
        
        if (result)
            System.out.println("Target is present in the array.");
        else
            System.out.println("Target is not present.");
    }
}
