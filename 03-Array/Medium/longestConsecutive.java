
/* Explanaton:
1)Add all elements from the array into a HashSet for quick lookup.
2)Iterate through each unique number in the HashSet.
3)Check if the current number is the start of a new sequence.
4)Count the length of the sequence by checking consecutive numbers.
5)Update the maximum sequence length if the current is longer.
6)Return the maximum length after checking all sequences.
 */
// TC O(n)
import java.util.HashSet;

class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set = new HashSet<>();

        if(nums.length == 0) return 0;

        // Add all numbers to the set
        for (int num : nums) {
            set.add(num);
        }

        int maxLength = 0;

        for (Integer num : set) {
            // Only start sequence if previous number is not in the set
            if (!set.contains(num - 1)) {
                int currentNum = num;
                int currentLength = 1;

                // Count consecutive numbers
                while (set.contains(currentNum + 1)) {
                    currentNum++;
                    currentLength++;
                }

                maxLength = Math.max(maxLength, currentLength);
            }
        }

        return maxLength;
    }
}
public class longestConsecutive {
    public static void main(String[] args) {
        Solution sol = new Solution();
        int[] arr = {100, 200, 1, 2, 3, 4};
        int result = sol.longestConsecutive(arr);
        System.out.println("The longest consecutive sequence is " + result);
    }
}

//  Better Approach

// import java.util.Arrays;

// class Solution {
//     public int longestConsecutive(int[] nums) {
//         int n = nums.length;
//         if(n == 0) return 0;

//         int lastNumber = Integer.MAX_VALUE;
//         int count = 0;
//         int longest = 1;
//          Arrays.sort(nums);
//         for (int i = 0; i < n; i++) {
//             if (nums[i]-1 == lastNumber) {
//                 count +=1;
//                 lastNumber = nums[i];
//             }else if (nums[i] != lastNumber) {
//                 count =1;
//                 lastNumber = nums[i];
//             }
//             longest = Math.max(longest, count);
//         }
//         return longest;
//     }
// }
// public class longestConsecutive {
//     public static void main(String[] args) {
//         Solution sol = new Solution();
//         int arr[] = {100, 200, 1, 2, 3, 4};
//        int solution = sol.longestConsecutive(arr);
//         System.out.println("The size of largest sequence is "+ solution);
//     }
// }







