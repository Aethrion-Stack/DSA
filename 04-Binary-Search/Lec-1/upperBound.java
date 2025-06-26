class Solution {
    public static int upperBound(int[] arr, int x, int n) {
        int low = 0, high = n - 1, ans = n; // Initialize ans to n, in case no element is greater than x
        while (low <= high) {
            int mid = (low + high) / 2;
            if (arr[mid] > x) {
                ans = mid;  // Update ans to mid because we found an element greater than x
                high = mid - 1;  // Try to find a smaller element that is still greater than x
            } else {
                low = mid + 1;  // If arr[mid] <= x, look on the right side of mid
            }
        }
        return ans; // Return the index of the first element greater than x, or n if no such element
    }
}

public class upperBound {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 5, 6, 8, 10}; // Sample array
        int x = 5;
        int n = arr.length;
        
        int result = Solution.upperBound(arr, x, n);
        System.out.println("Upper bound of " + x + " is at index: " + result);
    }
}

