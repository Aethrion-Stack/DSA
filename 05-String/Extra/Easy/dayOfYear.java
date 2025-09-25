import java.util.HashMap;

class Solution27 {
    public int dayOfYear(String date) {
        int year = Integer.parseInt(date.substring(0, 4));
        int month = Integer.parseInt(date.substring(5, 7));
        int day = Integer.parseInt(date.substring(8, 10));
        int numOfDay = 0;
        int[] arr = new int[] { 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31 };
        if (year % 4 == 0 && (year % 100 != 0 || year % 400 == 0)) {
            arr[1] += 1;
        }
        // January
        if (month == 1)
            return day;

        // Summing Days

        for (int i = 0; i < month-1; i++) {
             numOfDay += arr[i];
        }
        return numOfDay+day;
    }
}