/* This is CORRECT CODE */
import java.util.Scanner;

class Solution{
    // Partition function to place pivot element in the correct position
    static int partition(int[] arr, int low, int high) {
        int pivot = arr[low];  // Choose the first element as pivot
        int i = low;
        int j = high;
        int temp;

        while (i < j) {
            // Move i to the right until an element larger than pivot is found
            while (arr[i] <= pivot && i < high) {
                i++;
            }
            // Move j to the left until an element smaller or equal to pivot is found
            while (arr[j] > pivot && j > low) {
                j--;
            }
            // Swap elements if i and j have not crossed
            if (i < j) {
                temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        // Swap pivot with the element at index j
        temp = arr[low];
        arr[low] = arr[j];
        arr[j] = temp;
        return j;  // Return partition index
    }

    // QuickSort function
    public static void QuickSort(int[] arr, int low, int high) {
        if (low < high) {
            int pIndex = partition(arr, low, high);  // Get partition index

            QuickSort(arr, low, pIndex - 1);  // Recursively sort left half
            QuickSort(arr, pIndex + 1, high);  // Recursively sort right half
        }
    }
}

public class quickSort {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of array:");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.println("Enter the elements of array:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        Solution.QuickSort(arr, 0, n - 1);  // Call QuickSort

        System.out.println();
        System.out.print("Sorted array using Quick-Sort is: ");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
        sc.close();  // Close the scanner
    }
}
