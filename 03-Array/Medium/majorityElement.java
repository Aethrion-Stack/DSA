
// TC 16 ms(code written by me)

import java.util.HashMap;
import java.util.Map;

class Solution {
    public int majorityElement(int[] nums) {
        int n = nums.length;
        // Map<KEY , VALUE>
        Map<Integer, Integer> map = new HashMap<>(); // To store frequency of each element

        for (int i = 0; i < n; i++) {
            // Increment frequency count of current element
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);

            // If frequency of current element exceeds n/2, it's the majority element
            if (map.get(nums[i]) > n/2) {  // map.get(nums[i])  will return "VALUE" of nums[i]
                return nums[i];
            }
        }

        return 0; // Default return (though LeetCode guarantees a majority element exists)
    }
}

/* 
// Boyer-Moore Voting Algorithm (TC 2ms)

class Solution {
    public int majorityElement(int[] nums) {
        int count = 0;       // Vote count for the current candidate
        int candidate = 0;   // Current majority element candidate

        //  Boyer-Moore Voting Algorithm:
        // - Assumes a majority element exists (> n/2 times).
        // - We use a voting system where we cancel out different elements.
        // - At the end, the majority element will remain.

        for (int num : nums) {
            // If count is 0, we choose the current number as a new candidate
            if (count == 0) {
                candidate = num;
            }

            // Vote for candidate:
            // - If current number equals candidate → increase vote
            // - If it's different → cancel a vote
            count += (num == candidate) ? 1 : -1;
        }

        // After one full pass, the candidate will be the majority element
        return candidate;
    }
} */


/* class Solution {
    public int majorityElement(int[] nums) {
        int n = nums.length;
        int N = n/2;
        for (int i = 0; i < n; i++) {
             int count = 0;
             for(int j =0;j < n; j++){
                if(nums[i] == nums[j]){
                    count++;
                }
             }
             if(count > N){
                return nums[i];
             }
        }
      return -1;
    }
} */
public class majorityElement {
    public static void main(String[] args) {
        Solution sol = new Solution();
        //int arr[] = {3,2,3};
        int arr[] = {2,2,1,1,1,2,2};
        
        sol.majorityElement(arr);

        System.out.println("The element is " +  sol.majorityElement(arr));
    }
}
