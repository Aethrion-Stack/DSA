class Solution6 {
    public boolean rotateString(String s, String goal) {
        if (s.length() != goal.length()) {
            return false;
        }

        // Create a new string by concatenating s with itself
        String doubleS = s + s;

        // Check if goal is a substring of doubleS
        return doubleS.contains(goal);
    }
}

public class rotateString {
    public static void main(String[] args) {
        Solution6 solution = new Solution6();
        
        // Test cases
        System.out.println(solution.rotateString("abcde", "cdeab")); // true
        System.out.println(solution.rotateString("abcde", "abced")); // false
    }
}

