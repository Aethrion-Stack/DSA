

// Written by me TC: O(nlogn)
class Solution {
    public int NthRoot(int N, int M) {
        int low = 1;
        int high = M;
        
        while (low <= high) {
            int mid = (low + high) / 2;
            long power = power(mid, N);
            
            if (power == M) return mid;
            else if (power < M) low = mid + 1;
            else high = mid - 1;
        }

        return -1; // If no integer Nth root found
    }

    // Fast power function with overflow check
    private long power(int base, int exp) {
        long result = 1;
        for (int i = 0; i < exp; i++) {
            result *= base;
            if (result > Integer.MAX_VALUE) return Long.MAX_VALUE;
        }
        return result;
    }
}


public class Nthroot {
    public static void main(String[] args) {
        int n = 3, m = 27;
        int ans = Solution.NthRoot(n, m);
        System.out.println("The answer is: " + ans);
    }
}
/*
class Solution1 {
    public int NthRoot(int N, int M) {
        int low = 1;
        int high = M;

        while (low <= high) {
            int mid = (low + high) / 2;
            long NthRoot = (long)Math.pow(mid, N);  // Using Math.pow()

            if (NthRoot == M) return mid;
            else if (NthRoot < M) low = mid + 1;
            else high = mid - 1;
        }

        return -1; // If no integer Nth root found
    }
}
 */