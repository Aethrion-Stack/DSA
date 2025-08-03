
/* Approach:
       ✅ Summary of Steps (Revision Notes):
         Step 1:Find pivot (i) where nums[i] < nums[i+1] from the right.
         Step 2:Find next greater (j) from the end such that nums[j] > nums[i].
         Step 3:Swap nums[i] and nums[j].
         Step 4:Reverse everything after i to get the next permutation.
         Step 5:If no such i exists (array is in descending order), we just reverse the whole
                array to get the lowest permutation
 */
  // TC 0ms(Optimal Code)
class Solution {
    public void nextPermutation(int[] nums) {
        int n = nums.length;
        int i = n - 2;

        // Step 1: Find the first index from the right where nums[i] < nums[i+1]
        // This identifies the "pivot" — the number we need to swap to get a bigger permutation
        while (i >= 0 && nums[i] >= nums[i + 1]) {
            i--;
        }

        // Step 2: If such an index exists (i >= 0), find the number just larger than nums[i]
        if (i >= 0) {
            int j = n - 1;

            // Find the first number from the right that is greater than nums[i]
            while (nums[j] <= nums[i]) {
                j--;
            }

            // Step 3: Swap nums[i] and nums[j]
            // This makes the smallest change to increase the permutation
            swap(nums, i, j);
        }

        // Step 4: Reverse the subarray from i+1 to end to get the next smallest sequence
        // This ensures the suffix is in ascending order
        reverse(nums, i + 1, n - 1);
    }

    // Utility method to swap two elements
    private void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }

    // Utility method to reverse a subarray in-place
    private void reverse(int[] nums, int start, int end) {
        while (start < end) {
            swap(nums, start++, end--);
        }
    }
}
