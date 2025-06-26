import java.util.ArrayList;
import java.util.Collections;

class Solution {
    public ArrayList<Integer> leaders(int[] nums) {
        ArrayList<Integer> result = new ArrayList<>();
        int n = nums.length;

        // Step 1: Initialize maxFromRight with the last element
        // The rightmost element is always a leader
        int maxFromRight = nums[n - 1];
        result.add(maxFromRight);

        // Step 2: Traverse the array from right to left (excluding the last element)
        // We're looking for elements greater than or equal to all elements on their right
        for (int i = n - 2; i >= 0; i--) {
            // If current element is >= maxFromRight, it's a leader
            if (nums[i] >= maxFromRight) {
                maxFromRight = nums[i];     // Update maxFromRight
                result.add(maxFromRight);   // Add this leader to result list
            }
        }

        // Step 3: Leaders are collected in reverse order, so reverse them to match original order
        Collections.reverse(result);

        // Step 4: Return the final list of leaders
        return result;
    }
}


public class arrayLeader {
    public static void main(String[] args) {
        int arr[] = {4, 7, 1, 0};
        
        // Direct call to the 'leaders' function without passing 'n', as 'n' is not needed
        ArrayList<Integer> ans = Solution.leaders(arr);

        // Print leaders in their original order
        for (int i = 0; i < ans.size(); i++) {
            System.out.print(ans.get(i) + " ");
        }
    }
}
