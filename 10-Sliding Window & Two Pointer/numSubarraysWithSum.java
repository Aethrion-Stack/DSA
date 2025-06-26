
// 2ms TC
class Solution4 {
    public int numSubarraysWithSum(int[] nums, int goal) {
        return countAtMost(nums, goal) - countAtMost(nums, goal - 1);
    }
    // Helper method: count subarrays with sum at most 'goal'
    public int countAtMost(int[] nums, int goal) {
        if (goal < 0) return 0; // No valid subarrays possible

        int left = 0, sum = 0, count = 0;

        for (int right = 0; right < nums.length; right++) {
            sum += nums[right]; // Add current element

            // Shrink window if sum exceeds goal
            while (left <= right && sum > goal) {
                sum -= nums[left];
                left++;
            }

            // Add number of subarrays ending at 'right'
            count += right - left + 1;
        }

        return count;
    }

    public static void main(String[] args) {
        Solution4 sol = new Solution4();
        int[] arr = {1, 0, 1, 0, 1};
        System.out.println("The number of Sub-Arrays is : " + sol.numSubarraysWithSum(arr, 2));
    }
}

/*
 * // 1ms TC
  class Solution {
    public int numSubarraysWithSum(int[] nums, int goal){
        return countAtMost(nums, goal) - countAtMost(nums, goal - 1);
    }
    public int countAtMost(int[] nums, int goal) {

        int count = 0,sum = 0,left = 0,right = 0;

        if (goal < 0) return 0;
        while (right < nums.length) {
            sum += nums[right];

            while (sum > goal) {
                sum -= nums[left];
                left++;
            }
            count += right - left + 1;
            right++;
        }
        return count;
    }
}
 */




