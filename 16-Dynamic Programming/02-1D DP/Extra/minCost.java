/*
1578. Minimum Time to Make Rope Colorful
Medium

Alice has n balloons arranged on a rope.  
You are given:
- A 0-indexed string colors where colors[i] is the color of the ith balloon.
- A 0-indexed integer array neededTime where neededTime[i] is the time (in seconds) that Bob needs to remove the ith balloon.

Alice wants the rope to be colorful:
- She does not want two consecutive balloons to be of the same color.
- Bob can remove some balloons from the rope to make it colorful.

Task:
Return the minimum time Bob needs to make the rope colorful.

Example 1:
Input: colors = "abaac", neededTime = [1,2,3,4,5]
Output: 3
Explanation: Remove balloon at index 2 ('a') taking 3 seconds.
Rope becomes colorful. Total time = 3.

Example 2:
Input: colors = "abc", neededTime = [1,2,3]
Output: 0
Explanation: Rope is already colorful, no removals needed.

Example 3:
Input: colors = "aabaa", neededTime = [1,2,3,4,1]
Output: 2
Explanation: Remove balloons at index 0 and 4 (1 sec each).
Rope becomes colorful. Total time = 2.

Constraints:
- n == colors.length == neededTime.length
- 1 <= n <= 10^5
- 1 <= neededTime[i] <= 10^4
- colors contains only lowercase English letters.
*/


class Solution05 {
    public int minCost(String colors, int[] neededTime) {
        
    }
}