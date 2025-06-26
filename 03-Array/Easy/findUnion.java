
/* This is Correct Code */
//  https://leetcode.com/problems/merge-sorted-array/description/
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet; // Import for sorting

class Solution {
    // Function to return a list containing the union of the two arrays.
    public static ArrayList<Integer> findUnion(int arr1[], int arr2[], int n, int m) {
        HashSet<Integer> set = new HashSet<>();
        ArrayList<Integer> union = new ArrayList<>();
        
        // Adding elements from arr1 to the set
        for (int i = 0; i < n; i++) {
            set.add(arr1[i]);
        }
        
        // Adding elements from arr2 to the set
        for (int i = 0; i < m; i++) {
            set.add(arr2[i]);
        }
        
        // Adding elements from the set to the ArrayList
        for (int element : set) {
            union.add(element);
        }
        
        // Sorting the ArrayList
        Collections.sort(union);
        
        return union;
    }
}

public class findUnion{
    public static void main(String[] args) {
        int arr1[] = {1, 2, 3, 4, 5};
        int arr2[] = {2, 3, 5, 6, 7, 8};
        
        // Call the findUnion method and store the result
        ArrayList<Integer> union = Solution.findUnion(arr1, arr2, arr1.length, arr2.length);
        
        // Print the sorted union ArrayList
        System.out.println("Sorted Union: " + union);
    }
}
