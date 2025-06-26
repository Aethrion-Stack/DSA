import java.util.Arrays;

public class generatePermutation {

    // Function to print all the permutations of the array
    public static void printPermutations(int[] array, int start, int end) {
        // If start index is equal to end, a permutation is ready to be printed
        if (start == end) {
            System.out.println(Arrays.toString(array));
        } else {
            for (int i = start; i <= end; i++) {
                // Swap the current element with the starting element
                swap(array, start, i);
                // Recursively call for the next elements
                printPermutations(array, start + 1, end);
                // Backtrack to restore the original array
                swap(array, start, i);
            }
        }
    }

    // Helper function to swap two elements in an array
    public static void swap(int[] array, int i, int j) {
        int temp = array[i];
        array[i] = array[j];
        array[j] = temp;
    }

    public static void main(String[] args) {
        int[] array = {1, 2, 3}; // Example array
        System.out.println("All permutations of the array:");
        printPermutations(array, 0, array.length - 1);
    }
}

