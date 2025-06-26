import java.util.Stack;

class Solution {
    public boolean isValid(String s) {
        Stack<Character> st = new Stack<Character>();
        for (char it : s.toCharArray()) {
            if (it == '(' || it == '[' || it == '{')
                st.push(it);
            else {
                if (st.isEmpty()) 
                return false;
                char ch = st.pop();
                if ((it == ')' && ch == '(') || (it == ']' && ch == '[') || (it == '}' && ch == '{'))
                    continue;
                else
                    return false;
            }
        }
        return st.isEmpty();
    }
    
    public static void main(String[] args) {
        Solution solution = new Solution();
        String s = "()[{}()]";
        if (solution.isValid(s))
            System.out.println("True");
        else
            System.out.println("False");
    }
}

// Code 2
/*
 * import java.util.Stack;

class Solution {
    public boolean isValid(String s) {
        Stack<Character> st = new Stack<>();

        for (char it : s.toCharArray()) {
            if (it == '(' || it == '[' || it == '{') {
                st.push(it);
            } else {
                if (st.isEmpty()) return false;
                char ch = st.pop();
                if ((it == ')' && ch != '(') || 
                    (it == ']' && ch != '[') || 
                    (it == '}' && ch != '{')) {
                    return false;
                }
            }
        }
        return st.isEmpty();
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        String s = "({})"; // Correctly formatted string input
        if (sol.isValid(s))
            System.out.println("True");
        else
            System.out.println("False");
    }
}

 */
