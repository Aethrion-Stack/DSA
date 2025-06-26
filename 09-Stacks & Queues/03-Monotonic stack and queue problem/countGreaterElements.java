
// This Problem is not solved 
import java.util.ArrayList;
import java.util.List;

 class Solution5 {
    // Function to count elements greater to the right for each query
    public static List<Integer> countGreaterElementsToRight(int[] arr, int[] indices) {
        List<Integer> result = new ArrayList<>();
        
        // Process each query
        for (int queryIndex : indices) {
            int count = 0;
            int currentElement = arr[queryIndex];
            
            // Check elements to the right of the current index
            for (int i = queryIndex + 1; i < arr.length; i++) {
                if (arr[i] > currentElement) {
                    count++;
                }
            }
            
            // Add the count to the result list
            result.add(count);
        }
        
        return result;
    }

    public static void main(String[] args) {
        // Input array and queries
        int[] arr = {4, 7, 2, 5, 3};
        int[] indices = {1, 2, 0};

        // Solve the problem
        List<Integer> result = countGreaterElementsToRight(arr, indices);

        // Output the result
        // System.out.println("Input Array: ");
        // for (int val : arr) {
        //     System.out.print(val + " ");
        // }

        // System.out.println("\nQuery Indices: ");
        // for (int index : indices) {
        //     System.out.print(index + " ");
        // }

        System.out.println("\nOutput: ");
        System.out.println(result);
    }
}
