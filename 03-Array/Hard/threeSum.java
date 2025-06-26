

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Solution {
    public List<List<Integer>> threeSum(int[] arr) {
        List<List<Integer>> ans = new ArrayList<>();
        Arrays.sort(arr); // Sort the array to use the two-pointer technique
        int  n = arr.length;

        for (int i = 0; i < n; i++) {
            // Remove duplicates for the first element
            if (i != 0 && arr[i] == arr[i - 1]) continue;

            // Two pointers
            int j = i + 1;
            int k = arr.length - 1;
            while (j < k) {
                int sum = arr[i] + arr[j] + arr[k];
                if (sum < 0) {
                    j++; // Move the left pointer to the right
                } else if (sum > 0) {
                    k--; // Move the right pointer to the left
                } else {
                    List<Integer> temp = Arrays.asList(arr[i], arr[j], arr[k]);
                    ans.add(temp);
                    j++;
                    k--;
                    // Skip duplicates for the second element
                    while (j < k && arr[j] == arr[j - 1]) j++;
                    // Skip duplicates for the third element
                    while (j < k && arr[k] == arr[k + 1]) k--;
                }
            }
        }

        return ans; // Return the list of unique triplets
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
            for (Integer num : triplet) {
                System.out.print(num + " "); // Print each number in the triplet
            }
            System.out.print("] ");
        }
        System.out.println(); // Print a newline after all triplets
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