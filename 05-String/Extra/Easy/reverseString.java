package Easy;
/**
 * 344. Reverse String
 * 
 * Given an array of characters `s`, write a function that reverses the string.
 * 
 * Requirements:
 * - The input string is provided as a character array `s`.
 * - You must reverse the string by modifying the input array in-place.
 * - Use only O(1) extra memory.
 */


class Solution04 {
    public void reverseString(char[] s) {
        int n = s.length;
        
        for (int i = 0; i < n/2; i++) {
            char temp = s[i]; 
            s[i] = s[n-1-i];
            s[n-1-i] = temp;
        }
    }
}