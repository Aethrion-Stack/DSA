
class Solution5 {
    public boolean isIsomorphic(String s, String t) {
        // If strings have different lengths, they cannot be isomorphic
        if (s.length() != t.length())
            return false;

        // Arrays to keep track of the last seen position of each character
        // Assuming ASCII characters, so size is 256
        int[] mapS = new int[256];
        int[] mapT = new int[256];

        // Iterate through each character in both strings
        for (int i = 0; i < s.length(); i++) {
            char charS = s.charAt(i);  // Current char from string s
            char charT = t.charAt(i);  // Corresponding char from string t

            /*
             * If the last seen positions of charS and charT do not match,
             * it means they are mapped inconsistently.
             * For example, if charS was last seen at index 3 and charT at index 5,
             * that breaks the isomorphic condition.
             */
            if (mapS[charS] != mapT[charT])
                return false;

            /*
             * Update the last seen position for charS and charT to i+1
             * Using i+1 instead of i to distinguish from default 0 (meaning not seen before)
             */
            mapS[charS] = i + 1;
            mapT[charT] = i + 1;
        }

        // If no inconsistencies found, strings are isomorphic
        return true;
    }
}


/* // 11ms rintime
class Solution5 {
    public boolean isIsomorphic(String s, String t) {
        // Step 1: If lengths are not equal, they can't be isomorphic
        if (s.length() != t.length()) {
            return false;
        }

        // map1 will store mapping from characters of s to t
        // map2 will keep track of characters in t that are already mapped
        Map<Character, Character> map1 = new HashMap<>();
        Map<Character, Boolean> map2 = new HashMap<>();

        // Step 2: Iterate over both strings
        for (int i = 0; i < s.length(); i++) {
            char ch1 = s.charAt(i); // character from string s
            char ch2 = t.charAt(i); // character from string t

            // Case 1: If ch1 is already mapped
            if (map1.containsKey(ch1)) {
                // Check if the mapping is consistent
                if (map1.get(ch1) != ch2) {
                    return false; // mapping mismatch
                }
            } else {
                // Case 2: ch1 is not mapped yet
                // Check if ch2 is already mapped to another character
                if (map2.containsKey(ch2)) {
                    return false; // ch2 already mapped, can't map again
                } else {
                    // Establish new mapping from ch1 to ch2
                    map1.put(ch1, ch2);
                    map2.put(ch2, true); // Mark ch2 as used
                }
            }
        }

        // If all character mappings are consistent, the strings are isomorphic
        return true;
    }
}
*/
    

/* 
class Solution5 {
    public boolean isIsomorphic(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }
        
        Map<Character, Character> charMap = new HashMap<>();
        Map<Character, Character> reverseMap = new HashMap<>();
        
        for (int i = 0; i < s.length(); i++) {
            char original = s.charAt(i);
            char replacement = t.charAt(i);
            
            if (!charMap.containsKey(original)) {
                if (reverseMap.containsKey(replacement) && reverseMap.get(replacement) != original) {
                    return false;
                }
                charMap.put(original, replacement);
                reverseMap.put(replacement, original);
            } else {
                if (charMap.get(original) != replacement) {
                    return false;
                }
            }
        }
        
        return true;
    }
}

public class isIsomorphic {
    public static void main(String[] args) {
        Solution5 solution = new Solution5();
        System.out.println(solution.isIsomorphic("egg", "add")); // true
        System.out.println(solution.isIsomorphic("foo", "bar")); // false
        System.out.println(solution.isIsomorphic("paper", "title")); // true
        System.out.println(solution.isIsomorphic("badc", "baba")); // false
    }
}
*/