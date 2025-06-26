

// https://leetcode.com/problems/fruit-into-baskets/description/
import java.util.HashSet;

class Solution8 {
    public int totalFruit(int[] fruits) {
        int maxLen = 0;
        for (int i = 0; i < fruits.length; i++) {
            HashSet<Integer>set = new HashSet<>();
            for (int j = i; j < fruits.length; j++) {
                set.add(fruits[j]);
                if (set.size() <= 2) {
                    maxLen = Math.max(maxLen, j-i+1);
                }else{
                    break;
                }
            }
        }
        return maxLen;
    }
    public static void main(String[] args) {
        Solution8 sol = new Solution8();
        int[] arr = {3,3,3,1,2,1,1,2,3,3,4};
        System.out.println("The total number of fruits are: " + sol.totalFruit(arr));
    }
}

/* // Using HASHMAP
 * import java.util.HashMap;

class Solution {
    public int totalFruit(int[] fruits) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int left = 0, maxLen = 0;

        for (int right = 0; right < fruits.length; right++) {
            // Add current fruit to map and update its count
            map.put(fruits[right], map.getOrDefault(fruits[right], 0) + 1);

            // If more than 2 types of fruits, shrink the window from the left
            while (map.size() > 2) {
                map.put(fruits[left], map.get(fruits[left]) - 1);
                if (map.get(fruits[left]) == 0) {
                    map.remove(fruits[left]);
                }
                left++; // Move left side of window forward
            }

            // Update max length of valid window
            maxLen = Math.max(maxLen, right - left + 1);
        }

        return maxLen;
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        int[] fruits = {1, 2, 1, 2, 3};
        System.out.println("Max fruits collected: " + sol.totalFruit(fruits)); // Output: 4
    }
}

 */