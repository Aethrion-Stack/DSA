/*
Problem: 2437. Number of Valid Clock Times (Easy)

You are given a string `time` of length 5 representing the current time 
on a digital clock in the format "hh:mm". 

- Earliest possible time: "00:00"
- Latest possible time: "23:59"

In the string `time`, the digits represented by the '?' symbol are unknown, 
and must be replaced with a digit from 0 to 9.

Return an integer representing the number of valid clock times that can 
be created by replacing every '?' with a digit from 0 to 9.

Example 1:
Input: time = "?5:00"
Output: 2
Explanation: Replace '?' with 0 or 1 → "05:00" or "15:00". "25:00" is invalid.

Example 2:
Input: time = "0?:0?"
Output: 100
Explanation: Each '?' can be 0-9 → 10 choices for hours × 10 choices for minutes = 100

Example 3:
Input: time = "??:??"
Output: 1440
Explanation: Hours: 00-23 (24 choices), Minutes: 00-59 (60 choices), Total = 24 × 60 = 1440
*/


class Solution13 {
    public int countTime(String time) {
        // Split into characters
        char h1 = time.charAt(0);
        char h2 = time.charAt(1);
        char m1 = time.charAt(3);
        char m2 = time.charAt(4);

        int hourOptions = 0;
        int minuteOptions = 0;

        // Count valid hours
        if (h1 == '?' && h2 == '?') {
            hourOptions = 24; // 00–23
        } else if (h1 == '?') { // second digit known
            // h2 is fixed digit
            int d2 = h2 - '0';
            // if second digit <4 then first digit can be 0,1,2 otherwise only 0,1
            if (d2 <= 9) { // always true
                if (d2 <= 3)
                    hourOptions = 3; // h1 can be 0,1,2
                else
                    hourOptions = 2; // only 0 or 1
            }
        } else if (h2 == '?') { // first digit known
            int d1 = h1 - '0';
            if (d1 == 2)
                hourOptions = 4; // 20–23
            else
                hourOptions = 10; // 0d1: 00–09 or 10–19
        } else {
            // both digits fixed, check validity
            int hour = (h1 - '0') * 10 + (h2 - '0');
            hourOptions = (hour < 24) ? 1 : 0;
        }

        // Count valid minutes
        if (m1 == '?' && m2 == '?') {
            minuteOptions = 60; // 00–59
        } else if (m1 == '?') { // second digit known
            // first digit can be 0–5 always
            minuteOptions = 6;
        } else if (m2 == '?') { // first digit known
            int d1 = m1 - '0';
            if (d1 >= 0 && d1 <= 5)
                minuteOptions = 10; // 0–9 for second digit
            else
                minuteOptions = 0; // invalid first digit
        } else {
            int minute = (m1 - '0') * 10 + (m2 - '0');
            minuteOptions = (minute < 60) ? 1 : 0;
        }

        return hourOptions * minuteOptions;
    }
}
