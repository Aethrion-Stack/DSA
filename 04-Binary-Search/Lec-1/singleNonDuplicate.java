class Solution {
    public int singleNonDuplicate(int[] nums) {
        int n = nums.length;
        int low = 0;
        int high = n - 1;

        while (low < high) {
            int mid = low + (high - low) / 2;

            // Ensure mid is even, if odd shift it back to even
            if (mid % 2 == 1) mid--;

            // If the pair is not broken, move to the right half
            if (nums[mid] == nums[mid + 1]) {
                low = mid + 2;
            } else {
                high = mid;
            }
        }

        // At the end of the loop, low should point to the single element
        return nums[low];
    }
}

public class SingleNonDuplicate {
    public static void main(String[] args) {
        Solution solution = new Solution();
        int[] nums = {1, 1, 2, 2, 3, 4, 4};
        System.out.println("The single non-duplicate element is: " + solution.singleNonDuplicate(nums));
    }
}
