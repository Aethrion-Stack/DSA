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
        
    }
}