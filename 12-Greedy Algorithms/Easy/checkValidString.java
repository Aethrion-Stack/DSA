class Solution04 {
    public boolean checkValidString(String s) {
        int low = 0;     // minimum possible '(' count after interpreting chars so far
        int high = 0;    // maximum possible '(' count after interpreting chars so far

        for (char c : s.toCharArray()) {

            if (c == '(') {
                // '(' increases both min and max possible opens
                low++;
                high++;
            } 
            else if (c == ')') {
                // ')' decreases both min and max possible opens
                low--;
                high--;
            } 
            else { // '*'
                // '*' can be ')', empty, or '('
                // worst case (as ')'): decrease low
                // best case (as '('): increase high
                low--;
                high++;
            }

            // If even the maximum possible opens becomes negative,
            // that means too many ')' to even compensate with '*'
            if (high < 0) return false;

            // low cannot go below zero, because empty string is possible
            if (low < 0) low = 0;
        }

        // if low == zero, we can close all opens; otherwise invalid
        return low == 0;
    }
}
