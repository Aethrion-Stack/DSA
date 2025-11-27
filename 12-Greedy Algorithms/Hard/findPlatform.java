import java.util.Arrays;

class Solution08 {
    public int findPlatform(int[] Arrival, int[] Departure) {

        Arrays.sort(Arrival);      // process events in time order
        Arrays.sort(Departure);    // same for departures

        int n = Arrival.length;

        int i = 1;                 // pointer for next arrival
        int j = 0;                 // pointer for next departure

        int current = 1;           // first train already needs a platform
        int maxPlatform = 1;

        while (i < n && j < n) {

            // next event is an arrival
            if (Arrival[i] <= Departure[j]) {
                current++;         // one more train on the station
                i++;               // move to next arrival
            } 
            else {
                current--;         // a train leaves, platform freed
                j++;               // move to next departure
            }

            maxPlatform = Math.max(maxPlatform, current); // track peak load
        }

        return maxPlatform;
    }
}
