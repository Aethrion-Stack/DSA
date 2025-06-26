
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

/*
    Optimal Approach

import java.util.HashSet;
import java.util.Set;

class Solution {
    public int longestConsecutive(int[] nums) {
        int n = nums.length;
        if (n == 0)
            return 0;

        int longest = 1;
        Set<Integer> set = new HashSet<>();

        // Insert all elements into the set
        for (int num : nums) {
            set.add(num);
        }

        // Find the longest sequence
        for (int num : set) {
            // If 'num' is the starting number of the sequence
            if (!set.contains(num - 1)) {
                int currentNum = num;
                int count = 1;

                // Find consecutive numbers
                while (set.contains(currentNum + 1)) {
                    currentNum += 1;
                    count += 1;
                }
                
                longest = Math.max(longest, count);
            }
        }

        return longest;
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
 */



