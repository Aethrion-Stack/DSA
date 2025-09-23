

/*
1805. Number of Different Integers in a String
Easy

You are given a string `word` that consists of digits and lowercase English letters.

You will replace every non-digit character with a space. 
For example, "a123bc34d8ef34" will become " 123  34 8  34". 
Notice that you are left with some integers that are separated by at least one space: 
"123", "34", "8", and "34".

Return the number of different integers after performing the replacement operations on `word`.

Two integers are considered different if their decimal representations **without any leading zeros** are different.

Examples:

Example 1:
Input: word = "a123bc34d8ef34"
Output: 3
Explanation: The three different integers are "123", "34", and "8". 
Notice that "34" is only counted once.

Example 2:
Input: word = "leet1234code234"
Output: 2

Example 3:
Input: word = "a1b01c001"
Output: 1
Explanation: The three integers "1", "01", and "001" all represent the same integer 
because the leading zeros are ignored when comparing their decimal values.
*/

import java.util.*;

class Solution14 {
    public int numDifferentIntegers(String word) {
        StringBuilder sb = new StringBuilder();

        // Step 1: Replace all non-digit characters with space
        for (char c : word.toCharArray()) {
            if (Character.isDigit(c)) {
                sb.append(c);
            } else {
                sb.append(' ');
            }
        }

        // Step 2: Split the string on one or more spaces
        String[] tokens = sb.toString().split("\\s+");

        // Step 3: Use HashSet to store unique integers (without leading zeros)
        Set<String> set = new HashSet<>();
        for (String token : tokens) {
            if (!token.isEmpty()) {
                // Remove leading zeros
                String normalized = token.replaceFirst("^0+", "");
                if (normalized.isEmpty()) normalized = "0"; // handle all zeros
                set.add(normalized);
            }
        }

        // Step 4: Return the number of distinct integers
        return set.size();
    }
}



