/*
Problem: 551. Student Attendance Record I (Easy)

You are given a string s representing an attendance record for a student, 
where each character signifies whether the student was absent, late, or present. 
The record only contains the following characters:

'A' : Absent
'L' : Late
'P' : Present

A student is eligible for an attendance award if both of the following are true:
1. The student was absent ('A') for strictly fewer than 2 days total.
2. The student was never late ('L') for 3 or more consecutive days.

Return true if the student is eligible for an attendance award, otherwise return false.

Example 1:
Input: s = "PPALLP"
Output: true
Explanation: Fewer than 2 absences and never 3 consecutive L's.

Example 2:
Input: s = "PPALLL"
Output: false
Explanation: Student was late 3 consecutive days at the end.
*/


class Solution12 {
    public boolean checkRecord(String s) {
        int lateStreak = 0;
        int absentCount = 0;

        for (char c : s.toCharArray()) {
            if (c == 'A') {
                absentCount++;
                if (absentCount >= 2)
                    return false;
                lateStreak = 0; // reset because not L
            } else if (c == 'L') {
                lateStreak++;
                if (lateStreak >= 3)
                    return false;
            } else {
                // 'P' or any other char resets the late streak
                lateStreak = 0;
            }
        }
        return true; // eligible if never returned false
    }
}
