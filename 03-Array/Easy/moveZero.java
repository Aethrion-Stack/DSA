
/* This is Correct Code */
// TC 1ms
class Solution {
    public static void moveZeroes(int[] nums) {
        int i = 0; // Pointer to place the next non-zero element

        // First pass: move all non-zero elements to the front
        for (int j = 0; j < nums.length; j++) {
            if (nums[j] != 0) {
                nums[i] = nums[j];
                i++;
            }
        }

        // Second pass: fill the rest of the array with zeroes
        while (i < nums.length) {
            nums[i] = 0;
            i++;
        }
    }
}

public class moveZero {
    public static void main(String[] args) {
        int[] nums = {1, 0, 2, 3, 0, 4, 0, 1};

        Solution.moveZeroes(nums);

        // Print the array after shifting zeroes to the end
        for (int num : nums) {
            System.out.print(num + " ");
        }
    }
}
