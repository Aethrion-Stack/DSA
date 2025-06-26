// Brute force
  class Solution2 {
    public String reverseWords(String s) {
        // Step 1: Split the string by spaces
        String[] words = s.trim().split("\\s+");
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
        Solution2 solution = new Solution2();
        String s = "  the sky is   blue  ";
        System.out.println(solution.reverseWords(s)); // Output: "blue is sky the"
    }
}

//   Optimal Approach
 
//   class Solution {
//     public String reverseWords(String s) {
//         // Step 1: Trim leading and trailing spaces
//         s = s.trim();
//         StringBuilder reversed = new StringBuilder();
        
//         int end = s.length() - 1;
//         int start;
        
//         // Step 2: Iterate backwards through the string
//         while (end >= 0) {
//             // Find the start of the word
//             while (end >= 0 && s.charAt(end) == ' ') end--;
//             start = end;
//             while (start >= 0 && s.charAt(start) != ' ') start--;
            
//             // Add the word to the StringBuilder
//             if (end >= 0) {
//                 reversed.append(s.substring(start + 1, end + 1)).append(" ");
//             }
            
//             // Move to the next word
//             end = start - 1;
//         }
        
//         // Step 3: Convert StringBuilder to String, trimming any trailing space
//         return reversed.toString().trim();
//     }
// }

// public class reverseWords {
//     public static void main(String[] args) {
//         Solution solution = new Solution();
//         String s = "  the sky is   blue  ";
//         System.out.println(solution.reverseWords(s)); // Output: "blue is sky the"
//     }
// }

 
