/* This is CORRECT CODE */
import java.util.Scanner;
public class BubbleSort {
    static int n;
    static int[] arr; 
    void Sort(int arr[]){
        //int[] arr = new int[n];
        for (int i = 1; i < n -1; i++) {
            for (int j = 0; j < n-i-1; j++) {
                if(arr[j] > arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
                
            }
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
      System.out.print("Enter the size of array: ");
      n = sc.nextInt();

      arr = new int[n];

      System.out.print("Enter the array elements: ");
      for (int i = 0; i < n; i++) {
        arr[i] = sc.nextInt();
      }
      BubbleSort bs = new BubbleSort();
      bs.Sort(arr);

      System.out.println("Sorted array is:");
      for (int i = 0; i < n; i++){
        System.out.println(arr[i] + " ");
      }

    }
}


//   QUICK SORT CODE for GfG
/*

   import java.util.Scanner;

class Solution {
    // Function to sort an array using QuickSort algorithm
    static void quickSort(int arr[], int low, int high) {
        if (low < high) {
            // Find the partition index
            int pIndex = partition(arr, low, high);

            // Recursively sort elements before and after partition
            quickSort(arr, low, pIndex - 1);
            quickSort(arr, pIndex + 1, high);
        }
    }

    // Function to partition the array on the basis of pivot element
    static int partition(int arr[], int low, int high) {
        int pivot = arr[low];  // Choose the first element as pivot
        int i = low;  // Pointer for the left side
        int j = high;  // Pointer for the right side

        while (i < j) {
            // Move i to the right until we find an element greater than the pivot
            while (arr[i] <= pivot && i < high) {
                i++;
            }
            // Move j to the left until we find an element smaller or equal to the pivot
            while (arr[j] > pivot && j > low) {
                j--;
            }
            // Swap elements at i and j if i < j
            if (i < j) {
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        // Swap pivot with the element at j
        int temp = arr[low];
        arr[low] = arr[j];
        arr[j] = temp;

        return j;  // Return partition index
    }
}

public class QuickSortExample {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of array:");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.println("Enter the elements of the array:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        Solution.quickSort(arr, 0, n - 1);  // Call the quickSort function

        System.out.println();
        System.out.print("Sorted array using Quick-Sort is: ");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
        sc.close();  // Close the scanner
    }
}

 */