/*
    // Better Approach
 * import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int n = nums.length;
        ArrayList<Integer> ls = new ArrayList<>(); 

        HashMap<Integer, Integer> map = new HashMap<>();

        // Calculate the threshold
        int min = n / 3;

        // Count the occurrences of each element in the array
        for (int i = 0; i < n; i++) {
            int value = map.getOrDefault(nums[i], 0);
            map.put(nums[i], value + 1);

            // If the element occurs more than n/3 times and isn't already in the list, add it
            if (map.get(nums[i]) > min && !ls.contains(nums[i])) {
                ls.add(nums[i]);
            }

            // Stop if we already have 2 elements (since there can be at most 2 elements appearing more than n/3 times)
            if (ls.size() == 2) {
                break;
            }
        }
        return ls;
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

 */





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