
// Always use this approach while solving problems of threeSum and fourSum
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
// TC O(n2)
class Solution {
    /**
     *  Approach:
     * 3. Optimal Strategy (Sort + Two Pointers)
     * Time Complexity: O(n²)
     * 
     * 🔹 Steps:
     * 1. Sort the array.
     * 2. Fix one element (at index i) and use two pointers (left = i+1, right = n-1) 
     *    to find pairs such that arr[i] + arr[left] + arr[right] == 0
     * 3. If the sum == 0 → add to result.
     *    If sum < 0 → move left++ (need a bigger value).
     *    If sum > 0 → move right-- (need a smaller value).
     * 4. Skip duplicates for all positions: i, left, and right to ensure only unique triplets.
     * 
     * 🔥 Key Notes:
     * - Sorting helps in both two-pointer logic and easy duplicate detection.
     * - Skip duplicates using: 
     *      - `if (i > 0 && arr[i] == arr[i - 1]) continue;`
     *      - After adding a triplet, skip duplicate `left` and `right` values.
     */

    public List<List<Integer>> threeSum(int[] arr) {
        List<List<Integer>> ls = new ArrayList<>();
        Arrays.sort(arr); // Step 1: Sort the array

        int n = arr.length;

        // Step 2: Fix the first number and find the other two using two pointers
        for (int i = 0; i < n - 2; i++) {
            //  Skip duplicate i to avoid repeating the same triplet starting value
            if (i > 0 && arr[i] == arr[i - 1]) continue;

            int left = i + 1, right = n - 1;

            // Step 3: Use two-pointer to find pairs for arr[i]
            while (left < right) {
                int sum = arr[i] + arr[left] + arr[right];

                if (sum == 0) {
                    //  Found a valid triplet
                    ls.add(Arrays.asList(arr[i], arr[left], arr[right]));

                    left++;
                    right--;

                    // Skip duplicate values for left pointer
                    while (left < right && arr[left] == arr[left - 1]) left++;

                    // Skip duplicate values for right pointer
                    while (left < right && arr[right] == arr[right + 1]) right--;

                } else if (sum < 0) {
                    // Need a larger value → move left pointer
                    left++;
                } else {
                    // Need a smaller value → move right pointer
                    right--;
                }
            }
        }

        return ls; // Return the list of unique triplets
    }
}
public class threeSum {
    public static void main(String[] args) {
        // Example input array
        int[] arr = { -1, 0, 1, 2, -1, -4 };

        // Create an instance of the Solution class
        Solution solution = new Solution();

        // Call the threeSum method to get the result
        List<List<Integer>> ans = solution.threeSum(arr);

        // Print the resulting triplets
        for (List<Integer> triplet : ans) {
            System.out.print("[");
            for (int i = 0; i < triplet.size(); i++) {
                System.out.print(triplet.get(i));
                if (i < triplet.size() - 1) System.out.print(", ");
            }
            System.out.print("] ");
        }
        System.out.println(); // Newline after all triplets
    }
}


/*
  Better Approach
    
 * import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

class Solution {
    public List<List<Integer>> threeSum(int[] arr) {
        Set<List<Integer>> st = new HashSet<>();

        int n = arr.length;
        for (int i = 0; i < n; i++) {
            Set<Integer> hashset = new HashSet<>();
            for (int j = i + 1; j < n; j++) {
                // Calculate the 3rd element:
                int third = -(arr[i] + arr[j]);

                // Find the element in the set:
                if (hashset.contains(third)) {
                    List<Integer> temp = Arrays.asList(arr[i], arr[j], third);
                    temp.sort(null); // Sort the triplet to handle duplicates
                    st.add(temp); // Add to set for uniqueness
                }
                hashset.add(arr[j]);
            }
        }

        // Store the set elements in the answer:
        return new ArrayList<>(st);
    }
}

public class ThreeSum {
    public static void main(String[] args) {
        // Example input array
        int[] arr = { -1, 0, 1, 2, -1, -4 };
        
        // Create an instance of the Solution class
        Solution solution = new Solution();

        // Call the threeSum method to get the result
        List<List<Integer>> ans = solution.threeSum(arr);

        // Print the resulting triplets
        for (List<Integer> triplet : ans) {
            System.out.print("[");
            for (Integer num : triplet) {
                System.out.print(num + " "); // Print each number in the triplet
            }
            System.out.print("] ");
        }
        System.out.println(); // Print a newline after all triplets
    }
}

 */


/* 

   Brute Force Approach
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Set<List<Integer>> st = new HashSet<>(); // Set to store unique triplets
        int n = nums.length;

        // Check all possible triplets:
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                for (int k = j + 1; k < n; k++) {
                    if (nums[i] + nums[j] + nums[k] == 0) {
                        // Create a list for the triplet
                        List<Integer> temp = Arrays.asList(nums[i], nums[j], nums[k]);
                        temp.sort(null); // Sort the triplet to handle duplicates
                        st.add(temp); // Add the sorted triplet to the set
                    }
                }
            }
        }

        // Convert the set of triplets to a list and return:
        return new ArrayList<>(st);
    }
}

public class threeSum {
    public static void main(String[] args){
 // Example input array
 int[] nums = { -1, 0, 1, 2, -1, -4 };

 // Create an instance of Solution class
 Solution solution = new Solution();

 List<List<Integer>>ans = solution.threeSum(nums); 

  for (List<Integer> triplets : ans) {
    System.out.print("[");
    for (int num : triplets) {
        System.out.print(num +" ");
    }
    System.out.print("]");
  }
  System.out.println(); 
    }
}
*/