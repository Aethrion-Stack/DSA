class Solution {
    public int search(int[] nums, int target) {
        int low = 0, high = nums.length - 1;

        while (low <= high) {
           int mid = low + (high - low) / 2;

            // If mid points to the target
            if (nums[mid] == target)
                return mid;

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
        return -1; // Target is not present
    }
}

public class rotatedArray1 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        int[] nums = {7, 8, 9, 1, 2, 3, 4, 5, 6};
        int target = 1;
        int result = solution.search(nums, target);

        if (result == -1)
            System.out.println("Target is not present.");
        else
            System.out.println("The index is: " + result);
    }
}
