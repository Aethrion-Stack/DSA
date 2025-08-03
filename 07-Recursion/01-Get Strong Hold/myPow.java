class Solution2 {
    public double myPow(double x, int n) { // x^n
        double ans = 1.0;
        long power = n; // Use long to handle edge case of Integer.MIN_VALUE
                        // Integer.MIN_VALUE = -2^31 = -2147483648
        if (power < 0) {
            power = -power; // write power = -power when power < 0, because we're converting 
                            // a negative power to a positive one for easier computation.
            x = 1 / x;  // x^-2 = 1/x^2 
            
        }
        
        for (int i = 0; i < power; i++) {
            ans *= x;
        }
        
        return ans;
    }
    public static void main(String[] args) {
        Solution2 sol = new Solution2();
        System.out.println("The Power is " + sol.myPow(2.00000, 3));
        System.out.println("The Power is " + sol.myPow(2.00000, -3)); 
        System.out.println("The Power is " + sol.myPow(2.00000, 0));  
    }
}

/* // This code is not solved
   // Optimal Code
class Solution {
    public double myPow(double x, int n) {
        double ans = 1.0;
        long power = n; // Use long to avoid overflow for Integer.MIN_VALUE

        // If power is negative, invert x and make power positive to simplify computation (x^-n = 1 / x^n)
        if (power < 0) {
            power = -power;
            x = 1 / x;
        }

        // Binary Exponentiation: O(log n)
        while (power > 0) {
            if ((power % 2) == 1) {
                ans *= x;       // If current bit is 1, multiply x
            }
            x *= x;             // Square the base
            power /= 2;         // Shift power right (divide by 2)
        }

        return ans;
    }
} */