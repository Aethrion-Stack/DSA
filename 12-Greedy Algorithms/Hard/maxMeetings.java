import java.util.*;

class Solution06 {
    public int maxMeetings(int[] start, int[] end) {

        List<int[]> list = new ArrayList<>();

        for (int i = 0; i < start.length; i++) {
            list.add(new int[]{ start[i], end[i], i });
        }

        // Sort all meetings by their end times (earliest finishing first)
        Collections.sort(list, (a, b) -> a[1] - b[1]);

        int countMeeting = 0;
        int finishTime = 0;

        for (int[] m : list) {

            int startTime = m[0];
            int endTime = m[1];

            // If the meeting starts after the last selected meeting finishes,
            // we can safely include it 
            if (startTime > finishTime) {
                countMeeting++;

                // Update finish time to the end of the current meeting
                finishTime = endTime;
            }
        }

        // Count represents the maximum non-overlapping meetings possible
        return countMeeting;
    }
}
