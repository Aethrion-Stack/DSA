/* This is CORRECT CODE */
import java.util.*;

class Solution {
    // Merges two halves in sorted order
    public static void merge(int[] arr, int low, int mid, int high) {
        ArrayList<Integer> temp = new ArrayList<>(); // Temporary array
        int left = low;      // Starting index of the left half of the array
        int right = mid + 1;   // Starting index of the right half of the array

        // Storing elements in the temporary array in a sorted manner
        while (left <= mid && right <= high) {
            if (arr[left] <= arr[right]) {
                temp.add(arr[left]);
                left++;
            } else {
                temp.add(arr[right]);
                right++;
            }
        }

        // If elements on the left half are still left
        while (left <= mid) {
            temp.add(arr[left]);
            left++;
        }

        // If elements on the right half are still left
        while (right <= high) {
            temp.add(arr[right]);
            right++;
        }

        // Transferring all elements from the temporary array back to arr
        for (int i = low; i <= high; i++) {
            arr[i] = temp.get(i - low);
        }
    }

    // Recursive mergeSort function
    public static void mergeSort(int[] arr, int low, int high) {
        if (low >= high) return; // Base case
        int mid = (low + high) / 2;
        mergeSort(arr, low, mid);  // Sort the left half
        mergeSort(arr, mid + 1, high); // Sort the right half
        merge(arr, low, mid, high);  // Merge the two sorted halves
    }
}

public class mergesort {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        // Taking the size of the array from the user
        System.out.println("Enter the size of the array: ");
        int n = sc.nextInt();

        // Declaring the array and taking the elements from the user
        int[] arr = new int[n];
        System.out.println("Enter the elements of the array: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // Printing the array before sorting
        System.out.println("Before sorting array: ");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();

        // Calling mergeSort function
        Solution.mergeSort(arr, 0, n - 1);

        // Printing the array after sorting
        System.out.println("After sorting array: ");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
        
        sc.close(); // Closing the scanner
    }
}
