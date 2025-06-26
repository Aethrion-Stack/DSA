// Brute force
class Solution6 {
    public String reverseWords(String s) {
        // Step 1: Split the string by spaces
        // String[] words = s.trim().split("\\s+");

        String[] words = s.trim().split(" ");
        StringBuilder reversed = new StringBuilder();
        
        // Step 2: Iterate over the words array in reverse order
        for (int i = words.length - 1; i >= 0; i--) {
            reversed.append(words[i]);
            if (i > 0) {
                reversed.append(" ");
            }
        }
        
        // Step 3: Convert StringBuilder to String and return
        return reversed.toString();
    }
}

public class reverseWords {
    public static void main(String[] args) {
        Solution6 sol = new Solution6();
        String s = "  the sky is   blue  ";
        System.out.println(sol.reverseWords(s)); // Output: "blue is sky the"
    }
}