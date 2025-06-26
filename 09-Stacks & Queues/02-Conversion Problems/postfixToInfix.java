
// This code was written by me and minor errors corrected by AI and studied successfully
import java.util.Stack;

class Solution3 {
    
    static String postfixToInfix(String exp) {
        Stack<String> st = new Stack<>();

        for (int i = 0; i < exp.length(); i++) {
            char c = exp.charAt(i);

            // If the character is an operand, push it to the stack
            if (Character.isLetterOrDigit(c)) {
                st.push(Character.toString(c));
            }
            // If the character is an operator, pop two elements from the stack
            else {
                String t1 = st.pop();
                String t2 = st.pop();

                // Combine the two elements with the operator in between
                String con = "(" + t2 + c + t1 + ")";
                st.push(con);
            }
        }

        // The final result is the only element left in the stack
        return st.pop();
    }

    public static void main(String[] args) {
        String s = "AB-DE+F*/";
        System.out.println("The Postfix string is: " + s);
        System.out.println("The Infix string is: " + postfixToInfix(s));
    }
}
