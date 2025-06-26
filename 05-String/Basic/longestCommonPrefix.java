import java.util.Arrays;

class Solution4 {
    public String longestCommonPrefix(String[] strs) {
        if (strs == null || strs.length == 0) {
            return "";
        }

        StringBuilder result = new StringBuilder();
        
        // Sort the array so that the first and last strings are the most different
        Arrays.sort(strs);

        // Convert the first and last strings to char arrays
        char[] first = strs[0].toCharArray();
        char[] last = strs[strs.length - 1].toCharArray();

        // Compare characters of first and last string
        for (int i = 0; i < first.length; i++) {
            if (first[i] != last[i]) {
                // Stop when characters differ
                break;
            }
            // Append matching characters to the result
            result.append(first[i]);
        }

        return result.toString();
    }
}

public class longestCommonPrefix {
    public static void main(String[] args) {
        Solution4 solution = new Solution4();
        String[] words = {"flower", "flow", "flight"};
        System.out.println("Longest Common Prefix: " + solution.longestCommonPrefix(words));
    }
}



