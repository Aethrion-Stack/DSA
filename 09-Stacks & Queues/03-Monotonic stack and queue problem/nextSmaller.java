import java.util.Stack;

class Solution3 {
    // Method to find the next smaller elements
    public int[] nextSmaller(int[] a) {
        Stack<Integer> s = new Stack<>();
        int size = a.length;
        int[] result = new int[size]; // Array to store results

        for (int i = size - 1; i >= 0; i--) {
            // Remove elements from the stack that are not smaller
            while (!s.isEmpty() && s.peek() >= a[i]) {
                s.pop();
            }

            // Assign the next smaller element or -1 if no such element exists
            if (s.isEmpty()) {
                result[i] = -1;
            } else {
                result[i] = s.peek();
            }

            // Push the current element onto the stack
            s.push(a[i]);
        }

        return result;
    }
    public static void main(String[] args) {
        // Hardcoded input array
        int[] arr = {4, 8, 5, 2, 25};

        // Create an instance of the Solution3 class and call the method
        Solution3 solution = new Solution3();
        int[] result = solution.nextSmaller(arr);

        // Print the result
        System.out.println("Input array:");
        for (int val : arr) {
            System.out.print(val + " ");
        }

        System.out.println("\nNext smaller elements for each array element:");
        for (int val : result) {
            System.out.print(val + " ");
        }
    }
}

