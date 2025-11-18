import java.util.Arrays;

class Solution02 {
    public int arrayPairSum(int[] nums) {

        // Sorting ensures that optimal pairs are formed.
        // After sorting, pairing consecutive elements gives
        // the largest possible sum of the smaller numbers in each pair.
        Arrays.sort(nums);

        int sum = 0;

        // We only add the element at even indexes because:
        // After sorting, every pair is (nums[i], nums[i + 1]).
        // The minimum of each pair is always nums[i].
        // So, sum of mins = nums[0] + nums[2] + nums[4] + ...
        for (int i = 0; i < nums.length; i += 2) {
            sum += nums[i];
        }

        // Return the maximum possible sum of pair minimums.
        return sum;
    }
}
