


// TC O(n)
// Prefix Sum + HashMap
class Solution {
    public int subarraySum(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();
        map.put(0, 1); // to handle subarrays starting from index 0

        int count = 0, prefixSum = 0;

        for (int num : nums) {
            prefixSum += num;

            if (map.containsKey(prefixSum - k)) {
                count += map.get(prefixSum - k);
            }

            map.put(prefixSum, map.getOrDefault(prefixSum, 0) + 1);
        }

        return count;
    }
}

/*
 *    //Better Approach
 * 
 * class Solution {
    public int subarraySum(int[] nums, int k) {
        int n = nums.length; // size of the given array
        int cnt = 0; // number of subarrays
        
        // Iterate over the array to find subarrays
        for (int i = 0; i < n; i++) { // starting index i
            int sum = 0;
            for (int j = i; j < n; j++) { // ending index j
                // Calculate the sum of subarray [i...j]
                sum += nums[j];

                // Increase the count if sum == k
                if (sum == k) {
                    cnt++;
                }
            }
        }
        
        return cnt; // return the count of subarrays with sum k
    }
}

public class Main {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        int[] nums = {3, 1, 2, 4};
        int k = 6;
        
        int cnt = solution.subarraySum(nums, k);
        System.out.println("The number of subarrays is: " + cnt);
    }
}

 */



/*
    //  Brute-Force Approach
 * class Solution {
    public static int subarraySum(int[] nums, int S) {
        int n = nums.length;
        int count = 0;
        
        // Traverse the array
        for (int i = 0; i < n; i++) {
            int sum = 0;
            
            // Check all subarrays starting from index i
            for (int j = i; j < n; j++) {
                sum += nums[j];

                // If the sum of the subarray equals S, increment the count
                if (sum == S) {
                    count++;
                }
            }
        }
        return count;
    }
}

public class subArraySum {
    public static void main(String[] args) {
        int[] nums = {3, 1, 2, 4};
        int S = 6;

        // Create an instance of Solution or call static method directly
        int cnt = Solution.subarraySum(nums, S);
        
        System.out.println("The number of subarrays is: " + cnt);
    }
}

 */