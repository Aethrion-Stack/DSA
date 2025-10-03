/**
 * 357. Count Numbers with Unique Digits
 * 
 * Given an integer n, return the count of all numbers with unique digits, x, 
 * where 0 <= x < 10^n.
 * 
 * Example 1:
 * Input: n = 2
 * Output: 91
 * Explanation: The answer should be the total numbers in the range of 0 ≤ x < 100, 
 * excluding numbers like 11, 22, 33, 44, 55, 66, 77, 88, 99 
 * (which have repeated digits).
 * 
 * Example 2:
 * Input: n = 0
 * Output: 1
 * 
 * Constraints:
 * 0 <= n <= 8
 */


class Solution11 {
    public int countNumbersWithUniqueDigits(int n) {

        // ----------------------
        // Edge case:
        // ----------------------
        // If n = 0, the only number in the range 0 <= x < 1 is 0
        if (n == 0) return 1;

        // ----------------------
        // dp[i] will store the total count of numbers with unique digits
        // in the range 0 <= x < 10^i
        // ----------------------
        int[] dp = new int[n + 1];

        // ----------------------
        // Base cases:
        // ----------------------
        dp[0] = 1;  // Only number 0
        dp[1] = 10; // Numbers 0–9 (all single-digit numbers are unique)

        // ----------------------
        // Build dp[i] for i >= 2
        // ----------------------
        for (int i = 2; i <= n; i++) {

            // ----------------------
            // Step 1: Count numbers with exactly i digits using "shrinking choices"
            // ----------------------

            // First digit: cannot be 0 → 9 choices (1–9)
            int unique = 9;

            // Remaining digits: initially 9 digits left (0–9 except first digit)
            int available = 9;

            // Loop through remaining positions (2nd to i-th digit)
            for (int j = 1; j < i; j++) {
                // Multiply the current count by number of available digits
                // Each previous arrangement allows any available digit in this position
                unique *= available;

                // Reduce available digits for the next position (digits must be unique)
                available--;
            }

            // Step 2: Add all numbers together
            // ----------------------
            // dp[i-1] → numbers with fewer than i digits
            // unique → numbers with exactly i digits
            // dp[i] = total numbers with unique digits for 0 <= x < 10^i
            dp[i] = dp[i-1] + unique;
        }

        // Final result: total numbers with unique digits for 0 <= x < 10^n
        return dp[n];
    }
}

/*
--------------------------------------------
Key Concepts and Explanation:

1️⃣ dp[i] represents:
   Total numbers with unique digits in the range 0 ≤ x < 10^i.
   - Example: dp[1] = 10 (0–9)
             dp[2] = 91 (0–99 excluding 11,22,...,99)

2️⃣ Why include dp[i-1]:
   - dp[i-1] already counts numbers with fewer than i digits.
   - Example: dp[2] counts numbers 0–99, dp[1] already includes 0–9

3️⃣ Why add numbers with exactly i digits:
   - dp[i-1] only counts numbers with fewer digits.
   - Numbers with exactly i digits (like 10–99 for i=2) must be counted separately.

4️⃣ How to count exactly i-digit numbers ("shrinking choices"):

- First digit: 9 choices (1–9) → cannot be 0
- Second digit: 9 choices (0–9 excluding first)
- Third digit: 8 choices (0–9 excluding first two)
- Fourth digit: 7 choices (0–9 excluding first three)
- Fifth digit: 6 choices (0–9 excluding first four)
- Sixth digit: 5 choices (0–9 excluding first five)
- Seventh digit: 4 choices (0–9 excluding first six)
- Eighth digit: 3 choices (0–9 excluding first seven)
- Ninth digit: 2 choices (0–9 excluding first eight)
- Tenth digit: 1 choice (0–9 excluding first nine)

- Multiply these together for all i digits to get the total numbers with exactly i digits
- Example i=3: 9 * 9 * 8 = 648 numbers
- Example i=4: 9 * 9 * 8 * 7 = 4536 numbers
- Example i=5: 9 * 9 * 8 * 7 * 6 = 27216 numbers
- Example i=6: 9 * 9 * 8 * 7 * 6 * 5 = 136080 numbers
- Example i=7: 9 * 9 * 8 * 7 * 6 * 5 * 4 = 544320 numbers
- Example i=8: 9 * 9 * 8 * 7 * 6 * 5 * 4 * 3 = 1632960 numbers
- Example i=9: 9 * 9 * 8 * 7 * 6 * 5 * 4 * 3 * 2 = 3265920 numbers
- Example i=10: 9 * 9 * 8 * 7 * 6 * 5 * 4 * 3 * 2 * 1 = 3265920 numbers

⚠️ Note: For i > 10, total numbers with unique digits = 0 because there are only 10 digits (0–9)

5️⃣ Add it all together:
   dp[i] = dp[i-1] + unique
   - dp[i-1]: numbers with fewer than i digits
   - unique: numbers with exactly i digits

6️⃣ Quick Example for n=2:
   - 1-digit numbers: 0–9 → dp[1] = 10
   - 2-digit numbers with unique digits:
     - First digit 1–9 → 9 choices
     - Second digit 0–9 except first → 9 choices
     - Total = 9*9 = 81
   - dp[2] = 10 + 81 = 91

7️⃣ Key Idea:
   - For each new position, available digits shrink because digits cannot repeat.
   - Use multiplication to account for all arrangements.
   - dp[i] always includes numbers with fewer digits + numbers with exactly i digits.

--------------------------------------------
*/

