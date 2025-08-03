// 1. Define low and high as the range of possible answers
// 2. While low <= high:
//      a. Compute mid = (low + high) / 2
//      b. If mid satisfies the condition → store mid as a potential answer
//         - If looking for maximum valid answer → move right (low = mid + 1)
//         - If looking for minimum valid answer → move left (high = mid - 1)
//      c. If mid doesn't satisfy → eliminate that half
// 3. Return the best valid answer (stored in a variable)


// Using Binary Search
class Solution {
    public int mySqrt(int x) {
        int low = 1, high = x;
        // Binary search on the answers:
        while (low <= high) {
            long mid = (low + high) / 2;
            long midSquared = mid * mid;
            if (midSquared <= (long)(x)) {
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
