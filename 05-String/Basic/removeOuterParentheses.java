
   // Optimal Approach
  class Solution1 {
    public String removeOuterParentheses(String s) {
        StringBuilder result = new StringBuilder();
        int depth = 0;
        
        for (char c : s.toCharArray()) {
            if (c == '(') {
                if (depth > 0) {
                    result.append(c);
                }
                depth++;
            } else {
                depth--;
                if (depth > 0) {
                    result.append(c);
                }
            }
        }
        return result.toString();
    }
}

public class removeOuterParentheses {
    public static void main(String[] args) {
        Solution1 solution = new Solution1();
        String input = "(()())(())";
        String output = solution.removeOuterParentheses(input);
        System.out.println("Output: " + output);  // Expected: "()()()"
    }
}

 
/*
 * // Brute force
 * class Solution {
    public String removeOuterParentheses(String s) {
        StringBuilder result = new StringBuilder();  // stores the final result
        int balance = 0; // Tracks the balance of parentheses
        int start = 0;  // Marks the start of current primitive decomposition
        
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '(') {
                balance++;
            } else {
                balance--;
            }
            
            if (balance == 0) {
                // Found a complete primitive, strip the outermost parentheses
                result.append(s.substring(start + 1, i));
                start = i + 1;
            }
        }
        
        return result.toString();
    }
}

public class removeOuterParentheses {
    public static void main(String[] args) {
        Solution solution = new Solution();
        String input = "(()())(())";
        String output = solution.removeOuterParentheses(input);
        System.out.println("Output: " + output);  // Expected: "()()()"
    }
}

 */