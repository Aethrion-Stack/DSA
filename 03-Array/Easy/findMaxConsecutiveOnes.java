

/* This is Correct Code */
class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
         int maxCount = 0;
         int count = 0;
         int n = nums.length;
         for (int i = 0; i < n; i++) {
            if (nums[i] == 1) {
                count++;
            }else{
                count =0;
            }
            maxCount = Math.max(maxCount, count);
         }
         return maxCount;
    }
}
public class findMaxConsecutiveOnes {
    public static void main(String[] args) {
        int[] nums = {1, 1, 1, 0, 1, 0, 1, 1, 0, 0};
    Solution sol = new Solution();
        int Answer =  sol.findMaxConsecutiveOnes( nums);
       System.out.println(Answer);
    }
}

/*
 * class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int maxCount = 0;
        int count = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 1) {
                count++;
                maxCount = Math.max(count, maxCount);
            }else{ 
                count = 0;
            }
        }
        return maxCount;
    }
}
 */