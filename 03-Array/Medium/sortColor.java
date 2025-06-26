
import java.util.ArrayList;
import java.util.Collections;
// TC 1ms  (Approch 1)
class Solution {
    public void sortColors(int[] nums) {
        ArrayList<Integer> list = new ArrayList<>();

        // Copy elements to list
        for (int i = 0; i < nums.length; i++) {
            list.add(nums[i]);
        }

        // Sort the list
        Collections.sort(list);

        // Copy back to the array (in-place overwrite)
        for (int i = 0; i < nums.length; i++) {
            nums[i] = list.get(i);
        }
    }
}

public class sortColor {
    public static void main(String[] args) {
        int [] arr = {2,0,2,1,1,0};

        Solution sol = new Solution();
        sol.sortColors(arr);
    }
}


/*  // TC 0ms (Method 2)
    // DUTCH NATIONAL FLAG Method 
 * class Solution {
    public void sortColors(int[] nums) {
        // Initialize three pointers:
        // low   → boundary for 0s
        // mid   → current element being checked
        // high  → boundary for 2s
        int low = 0, mid = 0, high = nums.length - 1;

        // Continue processing until mid passes high
        while (mid <= high) {
            switch (nums[mid]) {

                // Case 0: Current number is 0
                // Case 0: When nums[mid] == 0

                // Swap it with the value at low and move both pointers forward
                case 0:
                    int temp0 = nums[low];
                    nums[low] = nums[mid];
                    nums[mid] = temp0;
                    low++;
                    mid++;
                    break;

                // Case 1: Current number is 1
                //Case 1: When nums[mid] == 1
                // It's already in the correct region, just move mid forward
                case 1:
                    mid++;
                    break;

                // Case 2: Current number is 2
                // Case 2: When nums[mid] == 2
                // Swap it with the value at high and move high pointer backward
                // Do not move mid because the swapped value might be 0 or 1 and needs re-check
                case 2:
                    int temp2 = nums[mid];
                    nums[mid] = nums[high];
                    nums[high] = temp2;
                    high--;
                    break;
            }
        }
    }
}

 */