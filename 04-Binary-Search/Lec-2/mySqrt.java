// Using Binary Search
class Solution {
    public int mySqrt(int x) {
        int low = 1, high = x;
        // Binary search on the answers:
        while (low <= high) {
            long mid = (low + high) / 2;
            long val = mid * mid;
            if (val <= (long)(x)) {
                // eliminate the left half:
                low = (int)(mid + 1);
            } else {
                // eliminate the right half:
                high = (int)(mid - 1);
            }
        }
        return high;
    }
}

public class mySqrt {
    public static void main(String[] args) {
        Solution solution = new Solution();
        int x = 28; // Example input
        int result = solution.mySqrt(x);
        System.out.println("The floor of square root of " + x + " is: " + result);
    }
}

/*
 * 
 * class Solution {
    public int mySqrt(int x) {
        int sqrtValue = (int) Math.floor(Math.sqrt(x));
        return sqrtValue;
    }
}

public class mySqrt {
    public static void main(String[] args) {
        Solution solution = new Solution();
        int x = 8; // Example input
        int result = solution.mySqrt(x);
        System.out.println("The square root of " + x + " is: " + result);
    }
}

 */
