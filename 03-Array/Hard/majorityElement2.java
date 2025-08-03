
    // Better Approach
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
// TC O(n)
class Solution {
    public List<Integer> majorityElement(int[] nums) {
        // Create a HashMap to store the frequency of each number
        HashMap<Integer, Integer> freq = new HashMap<>();

        // List to store elements that appear more than n/3 times
        List<Integer> result = new ArrayList<>();

        int n = nums.length;

        // Count frequency of each element
        for (int num : nums) {
            freq.put(num, freq.getOrDefault(num, 0) + 1); // Increase frequency count

            // If the current number appears more than n/3 times and is not already in result, add it
            if (freq.get(num) > n / 3 && !result.contains(num)) {
                result.add(num);
            }
        }

        // Return the list of majority elements (appearing more than n/3 times)
        return result;
    }
}
public class majorityElement2 {
    public static void main(String[] args) {
        Solution sol = new Solution();
        int arr[] = {11, 33, 33, 11, 33, 11};

        List<Integer> ans = sol.majorityElement(arr);

        // Output the result
        System.out.print("The majority elements are: ");
        for (int num : ans) {
            System.out.print(num + " ");
        }
        System.out.println();
    }
}







    // Brute-Force Approach
// import java.util.ArrayList;
// import java.util.List;

// class Solution {
//     public List<Integer> majorityElement(int[] nums) {
//         int n = nums.length;
//         ArrayList<Integer> list = new ArrayList<>();

//         for (int i = 0; i < n; i++) {
//             // Check if the element is not already in the list
//             if (!list.contains(nums[i])) {
//                 int count = 0;
//                 for (int j = 0; j < n; j++) {
//                     if (nums[i] == nums[j]) {
//                         count++;
//                     }
//                 }
//                 // Add the element if its count is greater than n/3
//                 if (count > (n / 3)) {
//                     list.add(nums[i]);
//                 }
//             }
//             // If we already have 2 elements, stop
//             if (list.size() == 2) {
//                 break;
//             }
//         }
        
//         return list;
//     }
// }


// public class majorityElements2{
// public static void main(String[] args) {
//     int arr[] = {11, 33, 33, 11, 33, 11};
//     Solution sol = new Solution();
//     List<Integer> ans = sol.majorityElement(arr);
//     System.out.print("The majority elements are: ");
//     for (int i = 0; i < ans.size(); i++) {
//         System.out.print(ans.get(i) + " ");
//     }
//     System.out.println();
// }
// }