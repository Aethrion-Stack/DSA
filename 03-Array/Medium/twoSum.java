

// Both Methods are IMP


/* This is Correct Code */
// Using HashMap
class Solution {
    public static int[] twoSum(int[] arr, int target) {
        // Create a HashMap to store the indices of the elements
        Map<Integer, Integer> map = new HashMap<>();

        // Iterate through the array
        for (int i = 0; i < arr.length; i++) {
            // Calculate the complement of the current element
            int complement = target - arr[i];

            // Check if the complement is already in the map
            if (map.containsKey(complement)) {
                // Return the indices of the two numbers
                return new int[] { map.get(complement), i }; //map.get(complement) → map.get(2) → returns 0 (index of 2)
            }

            // If not, store the current element and its index in the map
            map.put(arr[i], i);
        }

        // Return an empty array if no solution is found (though there will always be one solution)
        return new int[] {};
    }
}


public class twoSum {
    public static void main(String[] args) {
        int arr[] = {2, 6, 5, 8, 11};
        Solution sol = new Solution();
        int[] result = sol.twoSum(arr, 14);
        System.out.println(result);
    }
}


//   <---        --- Using Two Pointer   -------->

/*
  
 * import java.util.*;

class Solution {
    public static int[] twoSum(int[] arr, int target) {
        int n = arr.length;

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (arr[i] + arr[j] == target) {
                    return new int[]{i, j}; // Correct array return
                }
            }
        }

        return new int[]{-1, -1}; // In case no pair is found
    }
}


    public static void main(String args[]) {
        int n = 5;
        int[] arr = {2, 6, 5, 8, 11};
        int target = 14;
        String ans = twoSum(n, arr, target);
        System.out.println("This is the answer for variant 1: " + ans);
    }

}
 */

