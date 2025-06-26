/* This is Correct Code  */
import java.util.*;

class Solution {
    public static void bubbleSort(int[] arr, int n) {
        // Base case: If the array size is 1 or less, it's already sorted
        if (n == 1) return;

        // One pass of bubble sort, the largest element moves to the end
        for (int i = 0; i <= n - 2; i++) {
            if (arr[i] > arr[i + 1]) {
                int temp = arr[i];
                arr[i] = arr[i + 1];
                arr[i + 1] = temp;
            }
        }

        // Recursive call for the rest of the array (ignore the last sorted element)
        bubbleSort(arr, n - 1);
    }
}

public class RecursiveBubbleSort {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter the elements of array: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // Call bubbleSort function
        Solution.bubbleSort(arr, n);

        // Print sorted array
        System.out.println();
        System.out.print("Sorted array is: ");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }

        sc.close();
    }
}
