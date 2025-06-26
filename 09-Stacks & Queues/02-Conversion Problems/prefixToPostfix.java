// This code was written by me and minor errors were corrected by AI and studied sucessfuly 

import java.util.Stack;

class Solution6 {

    static String prefixToPostfix(String exp) {
        Stack<String> st = new Stack<>();

        for (int i = exp.length() - 1; i >= 0; i--) {
            char c = exp.charAt(i);

            // If the character is an operand, push it to the stack
            if (Character.isLetterOrDigit(c)) {
                st.push(Character.toString(c));
            } // If the character is an operator, pop two elements from the stack
            else {
                String t1 = st.pop();
                String t2 = st.pop();

                // Combine the two elements with the operator in between
                String con = t1 + t2 + c;
                st.push(con);
            }
        }
        // Final validation: Check if the stack contains exactly one element (A valid Postfix Expression must contain only 1 element at final)
        if (st.size() != 1) {
            return "Invalid Postfix Expression";
        }

        // The final result is the only element left in the stack
        return st.pop();
    }

    public static void main(String[] args) {
        String s = "/-AB*+DEF";
        System.out.println("The Prefix expression is: " + s);
        System.out.println("The Postfix expression is: " + prefixToPostfix(s));
    }
}
