import java.util.Arrays;
// Corect code
class Solution {
    public int[] maxSubArrayWithIndices(int[] nums) {
        int n = nums.length;
        int maxSum = Integer.MIN_VALUE;
        int sum = 0;

        int start = 0;
        int ansStart = 0;
        int ansEnd = 0;

        for (int i = 0; i < n; i++) {
            sum += nums[i];

            // If this is the best sum so far, update result and indices
            if (sum > maxSum) {
                maxSum = sum;
                ansStart = start;
                ansEnd = i;
            }

            // If sum drops below 0, reset and start new subarray
            if (sum < 0) {
                sum = 0;
                start = i + 1;
            }
        }

        // Extract the subarray using ansStart and ansEnd
        return Arrays.copyOfRange(nums, ansStart, ansEnd + 1);
    }

    // Main method to test the logic
    public static void main(String[] args) {
        Solution sol = new Solution();
        
        int[] nums = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        int[] result = sol.maxSubArrayWithIndices(nums);

        System.out.println("Maximum subarray: " + Arrays.toString(result));
    }
}

