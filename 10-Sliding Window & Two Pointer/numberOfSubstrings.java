import java.util.HashMap;

class Solution6 {
    public int numberOfSubstrings(String s) {
        HashMap<Character, Integer> freqMap = new HashMap<>();
        int left = 0;
        int count = 0;

        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            freqMap.put(c, freqMap.getOrDefault(c, 0) + 1);

            // Shrink the window until it contains at least one 'a', one 'b', and one 'c'
            while (freqMap.getOrDefault('a', 0) > 0 &&
                   freqMap.getOrDefault('b', 0) > 0 &&
                   freqMap.getOrDefault('c', 0) > 0) {
                // All substrings from 'left' to 'right' are valid
                count += s.length() - right;

                // Shrink the window by moving the left pointer
                char leftChar = s.charAt(left);
                freqMap.put(leftChar, freqMap.get(leftChar) - 1);
                left++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        Solution6 solution = new Solution6();
        
        String input1 = "abcabc";
        System.out.println("Output for input1: " + solution.numberOfSubstrings(input1)); // Expected output: 10
        
        String input2 = "aaacb";
        System.out.println("Output for input2: " + solution.numberOfSubstrings(input2)); // Expected output: 3
    }
}

/* 
import java.util.ArrayList;

class Solution6 {
    public int numberOfSubstrings(String s) {
        ArrayList<Character> list = new ArrayList<>();
        int left = 0;
        int count = 0;

        for (int right = 0; right < s.length(); right++) {
            list.add(s.charAt(right)); 
            while (list.contains('a') && list.contains('b') && list.contains('c')) {
                count += s.length() - right; // Count valid substrings
                list.remove(0); // Shrink the window
            }
        }
        return count;
    }

    public static void main(String[] args) {
        Solution6 solution = new Solution6();
        
        String input1 = "abcabc";
        System.out.println("Output for input1: " + solution.numberOfSubstrings(input1)); 
        
        String input2 = "aaacb";
        System.out.println("Output for input2: " + solution.numberOfSubstrings(input2)); 
    }
}
*/