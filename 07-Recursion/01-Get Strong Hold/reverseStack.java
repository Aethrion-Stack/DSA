import java.util.Stack;

class Solution5 { 
    // Method to reverse the stack using recursion
    static void reverse(Stack<Integer> s) {
        // Base case: if the stack is empty, return
        if (s.isEmpty()) {
            return;
        }
        
        // Remove the top element
        int temp = s.pop();
        
        // Recursively reverse the remaining stack
        reverse(s);
        
        // Insert the removed element at the bottom of the reversed stack
        insertNum(s, temp);
    }
    
    // Helper method to insert an element at the bottom of the stack
    public static void insertNum(Stack<Integer> s, int element) {
        // Base case: if the stack is empty, push the element
        if (s.isEmpty()) {
            s.push(element);
            return;
        }
        
        // Remove the top element
        int temp = s.pop();
        
        // Recursively insert the element at the bottom
        insertNum(s, element);
        
        // Push the saved element back to the stack
        s.push(temp);
    }

    // Example usage
    public static void main(String[] args) {
        Stack<Integer> stack = new Stack<>();
        stack.push(1);
        stack.push(2);
        stack.push(3);
        stack.push(4);
        
        System.out.println("Original Stack: " + stack);
        reverse(stack);
        System.out.println("Reversed Stack: " + stack);
    }
}
