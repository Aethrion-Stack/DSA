

/* This is Correct Code */
class Solution {
    public int singleNumber(int[] nums) {
        int n = nums.length;
        for (int i = 0; i < n; i++) {
            int num = nums[i];
            int count = 0;

            for (int j = 0; j < n; j++) {
                if(nums[j] == num){
                    count++;
                }
            }
            if(count == 1) { 
                return num;
            }
        }
        return -1;
    }
}
/*
   class Solution {
    public int singleNumber(int[] nums) {
        int result = 0;

        for (int num : nums) {
            result ^= num; // XOR cancels out duplicate numbers
        }

        return result;
    }
}
 */
public class singleNumber {
    public static void main(String[] args) {
       int nums[] = {4,1,2,1,2};
       Solution sol = new Solution();
       sol.singleNumber( nums);
       int answer = sol.singleNumber( nums);
       System.out.println(answer);
    }
}
