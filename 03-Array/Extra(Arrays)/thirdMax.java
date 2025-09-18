import java.util.Arrays;

class Solution5 {
    public int thirdMax(int[] nums) {
        Arrays.sort(nums); // sort ascending
        int distinctCount = 1; 
        int n = nums.length;
        int currentMax = nums[n-1];

        for (int i = n-2; i >= 0; i--) {
            if (nums[i] != currentMax) {
                distinctCount++;
                currentMax = nums[i];
            }
            if (distinctCount == 3) {
                return currentMax;
            }
        }
        return nums[n-1]; // if fewer than 3 distinct numbers, return the maximum
    }
}
/* 414. Third Maximum Number
   Given an integer array nums, return the third distinct maximum number in this array. 
   If the third maximum does not exist, return the maximum number. 
*/