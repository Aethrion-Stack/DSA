
import java.util.Deque;
import java.util.LinkedList;

class Solution10 {
    public String removeKdigits(String num, int k) {
        // Initialize a stack to store characters
        Deque<Character> stack = new LinkedList<>();
        
        // Traverse each character in the string
        for (int i = 0; i < num.length(); i++) {
            char current = num.charAt(i);
            
            // Remove digits from the stack while they are greater than the current digit
            // and we still have `k` digits to remove
            while (!stack.isEmpty() && k > 0 && stack.peek() > current) {
                stack.pop();
                k--;
            }
            
            // Push the current digit onto the stack
            stack.push(current);
        }
        
        // If there are still digits to remove, pop them from the stack
        while (k > 0 && !stack.isEmpty()) {
            stack.pop();
            k--;
        }
        
        // If the stack is empty after removing digits, return "0"
        if (stack.isEmpty()) return "0";
        
        // Build the result string from the stack
        StringBuilder res = new StringBuilder();
        while (!stack.isEmpty()) {
            res.append(stack.pop());
        }
        
        // Reverse the result because the stack gives digits in reverse order
        res.reverse();
        
        // Remove leading zeros
        while (res.length() > 0 && res.charAt(0) == '0') {
            res.deleteCharAt(0);
        }
        
        // If the result is empty after removing leading zeros, return "0"
        return res.length() == 0 ? "0" : res.toString();
    }

    // Example usage
    public static void main(String[] args) {
        Solution10 solution = new Solution10();

        String num1 = "1432219";
        int k1 = 3;
        System.out.println("Smallest number after removing " + k1 + " digits: " + solution.removeKdigits(num1, k1));

        String num2 = "10200";
        int k2 = 1;
        System.out.println("Smallest number after removing " + k2 + " digits: " + solution.removeKdigits(num2, k2));

        String num3 = "10";
        int k3 = 2;
        System.out.println("Smallest number after removing " + k3 + " digits: " + solution.removeKdigits(num3, k3));
    }
}
