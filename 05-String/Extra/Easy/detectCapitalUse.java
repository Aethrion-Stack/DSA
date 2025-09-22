package Easy;
class Solution07 {
    public boolean detectCapitalUse(String word) {
        int n = word.length();

        // count uppercase letters
        int upperCount = 0;
        for (char c : word.toCharArray()) {
            if (Character.isUpperCase(c)) upperCount++;
        }

        // valid cases:
        // 1. All letters are uppercase (upperCount == n)
        // 2. All letters are lowercase (upperCount == 0)
        // 3. Only the first letter is uppercase and the rest are lowercase
        if (upperCount == n) return true;        // all caps
        if (upperCount == 0) return true;        // all lowercase
        if (upperCount == 1 && Character.isUpperCase(word.charAt(0)))
            return true;                        // first letter only uppercase

        return false; // any other pattern is invalid
    }
}
