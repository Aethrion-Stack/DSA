/*
541. Reverse String II (Easy)

Given a string s and an integer k:

- Reverse the first k characters for every 2k characters counting from the start of the string.
- If there are fewer than k characters left, reverse all of them.
- If there are less than 2k but greater than or equal to k characters,
  then reverse the first k characters and leave the rest as original.

Example:
s = "abcdefg", k = 2
Output = "bacdfeg"

Constraints:
1 <= s.length <= 10^4
s consists of only lowercase English letters.
1 <= k <= 10^4
*/


class Solution17 {
    public String reverseStrII(String s, int k) {
        if (s == null || s.length() == 0 || k <= 0) {
            return s;
        }

        char[] arr = s.toCharArray();

        for (int i = 0; i < arr.length; i += 2 * k) {
            int end = Math.min(i + k - 1, arr.length - 1);
            reverse(arr, i, end); // call helper to reverse between i and end
        }

        return new String(arr);
    }

    public void reverse(char[] arr, int left, int right) {
        while (left < right) {
            char temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }
    }
}
