
import java.util.*;
// TC 5ms
class Solution {
    public static int missingNumber(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for (int num : nums) {
            set.add(num);
        }

        for (int i = 0; i <= nums.length; i++) {
            if (!set.contains(i)) {
                return i;
            }
        }

        return -1;
    }
}

/*
 * class Solution {
    public int missingNumber(int[] nums) {
        int n = nums.length;
        int totalsum = n * (n + 1) / 2;
        int sum = 0;
        for(int num : nums)
        {
            sum += num;
        }
        return totalsum - sum;
    }
}
 */

public class missingElement {
    public static void main(String[] args) {
        int[] nums = {1,2,3,5};
        int sol = Solution.missingNumber(nums);

       System.out.println(sol);
    }
}
