import java.util.Stack;

class Solution11 {
    public int largestRectangleArea(int[] heights) {
        int[] nse = nextSmaller(heights);
        int[] pse = prevSmaller(heights);

        int maxi = 0;
        for (int i = 0; i < heights.length; i++) {
            // Calculate the area for each bar
            maxi = Math.max(maxi, heights[i] * (nse[i] - pse[i] - 1));
        }
        return maxi;
    }

    public int[] nextSmaller(int[] heights) {
        Stack<Integer> s = new Stack<>();
        int size = heights.length;
        int[] result = new int[size]; // Array to store results

        for (int i = size - 1; i >= 0; i--) {
            // Remove indices from the stack that are not smaller
            while (!s.isEmpty() && heights[s.peek()] >= heights[i]) {
                s.pop();
            }

            // Assign the next smaller element or size if no such element exists
            if (s.isEmpty()) {
                result[i] = size;
            } else {
                result[i] = s.peek();
            }

            // Push the current index onto the stack
            s.push(i);
        }

        return result;
    }

    public int[] prevSmaller(int[] heights) {
        Stack<Integer> s = new Stack<>();
        int size = heights.length;
        int[] result = new int[size];

        for (int i = 0; i < size; i++) {
            // Remove indices from the stack that are not smaller
            while (!s.isEmpty() && heights[s.peek()] >= heights[i]) {
                s.pop();
            }

            // Assign the previous smaller element or -1 if no such element exists
            if (s.isEmpty()) {
                result[i] = -1;
            } else {
                result[i] = s.peek();
            }

            // Push the current index onto the stack
            s.push(i);
        }

        return result;
    }

    public static void main(String[] args) {
        Solution11 sol = new Solution11();
        int arr[] = {2, 1, 5, 6, 2, 3, 1};
        System.out.println("The largest area in the histogram is " + sol.largestRectangleArea(arr));
    }
}
