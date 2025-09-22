package Easy;

/*
LeetCode 58. Length of Last Word
--------------------------------
Given a string s consisting of words and spaces, return the length of 
the last word in the string.

A word is defined as a maximal substring consisting of non-space 
characters only.
*/
class Solution01 {
    public int lengthOfLastWord(String s) {
        
        String[] arr = s.trim().split("\\s+");
        return arr[arr.length-1].length();
    }
}