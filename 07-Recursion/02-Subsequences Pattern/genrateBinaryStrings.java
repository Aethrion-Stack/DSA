import java.util.*;


// TC O(2^n) Worst Case
// Note: This code uses Backtrscking  + DFS ,so learn this approach even if its wrost case
class Solution {
    public List<String> generateBinaryStrings(int n) {
        List<String> result = new ArrayList<>();
    // Start recursive generation:
    // n → desired length of string
    // "" → starting with an empty string
    // '0' → assume last character was '0' to allow placing '1' at index 0
    // result → list to store valid binary strings
        generate(n, "", '0', result);
        Collections.sort(result); // To ensure lexicographical order
        return result;
    }

    // Recursive backtracking function
    private void generate(int n, String current, char lastChar, List<String> result) {
        if (current.length() == n) {
            result.add(current);
            return;  /*  return acts as a base case, like “Stop here, this path is done, 
                         go back (backtrack) and try another option.” */
        }

        // Always safe to add '0'
      // Option 1: Always safe to add '0' to the string
       // Since '0' does not cause any invalid "11" pattern
        generate(n, current + "0", '0', result);

        // Only add '1' if previous char was not '1'
        // Option 2: Add '1' only if the last character was not '1'
    // This ensures we don't have consecutive '1's like "11"
        if (lastChar != '1') { 
            generate(n, current + "1", '1', result);//'1' → updates lastChar to '1' for the next recursive step
        }
    }

    // Driver method for testing
    public static void main(String[] args) {
        Solution sol = new Solution();
        List<String> binaryStrings = sol.generateBinaryStrings(3);
        System.out.println("Valid binary strings without consecutive 1s:");
        for (String s : binaryStrings) {
            System.out.println(s);
        }
    }
}
