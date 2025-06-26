
  // OPTIMAL 
  class Solution3 {
    public String largestOddNumber(String num) {
        String largestOdd = "";

        // Traverse the string from the end to the beginning
        for (int i = num.length() - 1; i >= 0; i--) {
            // Check if the current digit is odd
            if (num.charAt(i) % 2 != 0) {  // if True  => num is Odd
                // If it's odd, take the substring from the start to this index
                largestOdd = num.substring(0, i + 1);
                break; // No need to continue once we find the largest odd number
            }
        }
        
        return largestOdd;
    }
}

public class largestOddNumber {
    public static void main(String[] args) {
        Solution3 solution = new Solution3();
        System.out.println(solution.largestOddNumber("35427")); // Output: "35427"
        System.out.println(solution.largestOddNumber("42068")); // Output: ""
        System.out.println(solution.largestOddNumber("1020301")); // Output: "1020301"
    }
}


/* 
    // BRUTE FORCE 
class Solution {
    public String largestOddNumber(String num) {
        String largestOdd = "";
        int n = num.length();

        // Generate all possible substrings
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j <= n; j++) {
                String substring = num.substring(i, j);
                
                // Check if the substring is odd
                if (substring.charAt(substring.length() - 1) % 2 != 0) {
                    // Compare with the current largest odd number
                    if (largestOdd.isEmpty() || Integer.parseInt(substring) > Integer.parseInt(largestOdd)) {
                        largestOdd = substring;
                    }
                }
            }
        }
        
        return largestOdd;
    }
}

public class largestOddNumber {
    public static void main(String[] args) {
        Solution solution = new Solution();
        System.out.println(solution.largestOddNumber("35427")); // Output: "35427"
        System.out.println(solution.largestOddNumber("42068")); // Output: ""
        System.out.println(solution.largestOddNumber("1020301")); // Output: "1020301"
    }
}
    */
