import java.util.Stack;

class Solution4 {
    // Function to sort the stack
    public Stack<Integer> sort(Stack<Integer> s) {
        // Base case: If the stack is empty, return it
        if (s.isEmpty()) {
            return s;
        }

        // Step 1: Remove the top element
        int top = s.pop();

        // Step 2: Sort the remaining stack recursively
        sort(s);

        // Step 3: Insert the top element in the sorted order
        sortedInsert(s, top);

        return s;
    }

    // Helper function to insert an element into the sorted stack
    public void sortedInsert(Stack<Integer> s, int element) {
        // Base case: If the stack is empty or the top element is smaller or equal
        if (s.isEmpty() || s.peek() <= element) {
            s.push(element);
            return;
        }

        // Remove the top element
        int top = s.pop();

        // Recur for the remaining elements
        sortedInsert(s, element);

        // Push the removed element back
        s.push(top);
    }
}




