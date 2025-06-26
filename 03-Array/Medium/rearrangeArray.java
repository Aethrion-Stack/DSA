
// TC 3ms
class Solution {
    public int[] rearrangeArray(int[] nums) {
        int[] result = new int[nums.length];
        int posIndex = 0, negIndex = 1; // Start positive at even index, negative at odd

        for (int num : nums) {
            if (num > 0) {
                result[posIndex] = num;
                posIndex += 2;
            } else {
                result[negIndex] = num;
                negIndex += 2;
            }
        }

        return result;
    }
}


/* // TC 9ms   (Written by Me)
class Solution {
    public int[] rearrangeArray(int[] nums) {
        // Create two ArrayLists to store positive and negative numbers separately
        ArrayList<Integer> pos = new ArrayList<>();
        ArrayList<Integer> neg = new ArrayList<>();

        int n = nums.length;

        // Step 1: Separate the input array into positive and negative numbers
        for (int i = 0; i < n; i++) {
            if (nums[i] > 0)
                pos.add(nums[i]);  // Add to positive list
            else
                neg.add(nums[i]);  // Add to negative list
        }

        // Step 2: Rebuild the array with alternating positive and negative values
        // Always start with a positive number (as per problem statement)
        for (int i = 0; i < n / 2; i++) {
            nums[2 * i] = pos.get(i);       // Place positive at even index
            nums[2 * i + 1] = neg.get(i);   // Place negative at odd index
        }

         return nums; // Return the rearranged array
    }
}
*/

public class rearrangeArray {
    public static void main(String[] args) {
        int arr[] = {1,2,-4,-5};
        
        Solution sol = new Solution();
        int [] rearrangeArray = sol.rearrangeArray(arr);
        for (int element : rearrangeArray) {
        System.out.print(element + " ");
        }
        
    }
}
