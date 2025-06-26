
        // Optimal Approach
        
    class Solution {
    public static int lowerBound(int[] arr, int n, int x) {
        int low = 0, high = n - 1;
        int ans = n; // initialize with n as a fallback (out of bounds)

        while (low <= high) {
            int mid = low + (high - low) / 2;  // This avoids potential overflow

            // If arr[mid] is greater than or equal to x, it's a potential answer
            if (arr[mid] >= x) {
                ans = mid;    // store the current index as a potential answer
                high = mid - 1;  // try finding a smaller valid index on the left
            } else {
                low = mid + 1;  // look on the right side
            }
        }
        return ans;
    }
}

public class lowerBound {
    public static void main(String[] args) {
        int arr[] = {3, 5, 8, 15, 19};
        int Answer = Solution.lowerBound(arr, arr.length, 8);

        System.out.println(Answer);  // Expected output: 2
    }
}

 

/*
 *      Brute-Force Approach
 
 class Solution {
    public static int lowerBound(int []arr, int n, int x) {
        
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] >= x) {
                return i;
            }
        }
        return n;
    }
}
public class lowerBound {
    public static void main(String[] args) {
        int arr[] = {3,5,8,15,19};
        int Answer = Solution.lowerBound(arr,5 ,8 );

        System.out.println(Answer);
    }
}
  
 */