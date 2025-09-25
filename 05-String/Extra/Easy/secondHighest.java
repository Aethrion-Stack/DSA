import java.util.HashSet;
import java.util.ArrayList;
import java.util.Collections;

/**
 * 1796. Second Largest Digit in a String
 * 
 * Given an alphanumeric string s, return the second largest numerical digit 
 * that appears in s, or -1 if it does not exist.
 * 
 * An alphanumeric string is a string consisting of lowercase English letters 
 * and digits.
 * 
 * Example 1:
 * Input: s = "dfa12321afd"
 * Output: 2
 * Explanation: The digits that appear in s are [1, 2, 3].
 * The second largest digit is 2.
 * 
 * Example 2:
 * Input: s = "abc1111"
 * Output: -1
 * Explanation: The digits that appear in s are [1].
 * There is no second largest digit.
 */

class Solution24 {
    public int secondHighest(String s) {
        HashSet<Integer> set = new HashSet<>();

        for (char c : s.toCharArray()) {
            if (Character.isDigit(c)) {
                set.add(Character.getNumericValue(c));
            }
        }

        // Convert set to a list to sort
        ArrayList<Integer> list = new ArrayList<>(set);
        Collections.sort(list);

        // If less than 2 distinct digits, return -1
        if (list.size() < 2) return -1;

        // Return second highest
        return list.get(list.size() - 2);
    }
}
