import java.util.Arrays;

class Solution16 {
    public char findTheDifference(String s, String t) {
        // Convert strings to char arrays
        char[] sArr = s.toCharArray();
        char[] tArr = t.toCharArray();
        
        // Sort both arrays
        Arrays.sort(sArr);
        Arrays.sort(tArr);
        
        // Compare characters
        for (int i = 0; i < sArr.length; i++) {
            if (sArr[i] != tArr[i]) {
                return tArr[i]; // First mismatch is the added char
            }
        }
        
        // If all previous characters match, the added char is the last one in t
        return tArr[tArr.length - 1];
    }
}