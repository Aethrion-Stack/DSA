
/* This is Correct Code */

class Solution {
    public int removeDuplicates(int[] nums) {
        if (nums.length == 0) return 0;

        int i = 0; // slow pointer

        for (int j = 1; j < nums.length; j++) {
            if (nums[j] != nums[i]) {
                i++;
                nums[i] = nums[j];
            }
        }

        return i + 1; // number of unique elements
    }
}


public class duplicateElement {
    public static void main(String[] args) {
        // int[] nums = {1,1,2,2,2,3,3};
        // int[] nums = {1,1,2};
        int[] nums = {0, 0, 1, 1, 1, 2, 2, 3, 3, 4};

        // Create an instance of the Solution class
        Solution solution = new Solution();
        int uniqueElements = solution.removeDuplicates(nums);
        
        System.out.println("Number of unique elements: " + uniqueElements);
    }
}
