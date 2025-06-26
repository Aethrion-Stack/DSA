/* This is Correct Code */
import java.util.Scanner;

// Q) Given an array of integers nums, return the value of the largest element in the array.

// class Solution {
//     public int largestElement(int[] nums) {
//         int max = nums[0]; // Assume first element is the largest
//         for (int i = 1; i < nums.length; i++) {
//             if (nums[i] > max) {
//                 max = nums[i]; // Update max if current element is larger
//             }
//         }
//         return max; // Return the largest value
//     }
// }

class Solution {
    public static void largest(int[] arr) {
        // Initialize count with the first element of the array
        int count = arr[0];
        
        // Loop through the array starting from the second element
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > count) {
                count = arr[i];  // Update count if a larger element is found
            }
        }
        
        // Print the largest number
        System.out.println("Largest number is: " + count);
    }
}

public class largestNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        
        System.out.println("Enter the elements of the array:");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        
        Solution.largest(arr);  // Call the function to find the largest number
        sc.close();
    }
}
