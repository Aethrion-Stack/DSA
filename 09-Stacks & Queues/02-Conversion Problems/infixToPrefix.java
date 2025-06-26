
// This code was written by me and minor errors wee corrected by AI

import java.util.Stack;
class Solution2 {
    // Method to define operator precedence
    static int Prec(char c) {
        return switch (c) {
            case '+', '-' -> 1;
            case '*', '/' -> 2;
            case '^' -> 3;
            default -> -1;
        };
    }

    // Method to convert infix expression to prefix
    static String infixToPrefix(String exp) {
        StringBuilder result = new StringBuilder();
        StringBuilder sb = new StringBuilder(exp);
        Stack<Character> st = new Stack<>();

        // Reverse the input string
        sb.reverse();

        // Traverse the reversed string
        for (int i = 0; i < sb.length(); i++) {
            char c = sb.charAt(i);

            // If the character is an operand, add it to the result
            if (Character.isLetterOrDigit(c)) {
                result.append(c);
            }
            // If the character is a closing parenthesis ')', push it onto the stack
            else if (c == ')') {
                st.push(c);
            }
            // If the character is an opening parenthesis '(', pop and add to result until ')' is found
            else if (c == '(') {
                while (!st.isEmpty() && st.peek() != ')') {
                    result.append(st.pop());
                }
                if (!st.isEmpty() && st.peek() == ')') {
                    st.pop();
                }
            }
            // If the character is an operator
            else {
                while (!st.isEmpty() && Prec(c) < Prec(st.peek())) {
                    result.append(st.pop());
                }
                st.push(c);
            }
        }

        // Pop all the operators from the stack
        while (!st.isEmpty()) {
            if (st.peek() == '(') {
                return "Invalid Statement";
            }
            result.append(st.pop());
        }

        // Reverse the result to get the prefix expression
        return result.reverse().toString();
    }

    public static void main(String[] args) {
        String s = "F+D-C*(B+A)";

        System.out.println("The Infix string is: " + s);
        System.out.println("The Prefix string is: " + infixToPrefix(s));
    }
}
