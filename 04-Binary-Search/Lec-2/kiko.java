       //  Not Solved!!!!!!!!!
    
       // Using Binary Search
class Solution {
    // Helper method to find the maximum number of bananas in a pile.
    public int findMax(int[] piles) {
        int maxi = Integer.MIN_VALUE;
        int n = piles.length;
        // Find the maximum value:
        for (int i = 0; i < n; i++) {
            maxi = Math.max(maxi, piles[i]);
        }
        return maxi;
    }

    // Helper method to calculate the total hours needed for a given eating speed.
    public int calculateTotalHours(int[] piles, int hourly) {
        int totalH = 0;
        int n = piles.length;
        // Calculate total hours required:
        for (int i = 0; i < n; i++) {
            totalH += Math.ceil((double) piles[i] / (double) hourly);
        }
        return totalH;
    }

    // Method to find the minimum eating speed using binary search.
    public int minEatingSpeed(int[] piles, int h) {
        int low = 1, high = findMax(piles);

        // Apply binary search:
        while (low <= high) {
            int mid = (low + high) / 2;
            int totalH = calculateTotalHours(piles, mid);
            if (totalH <= h) {
                high = mid - 1; // Try to find a slower (smaller) speed.
            } else {
                low = mid + 1; // Increase the speed.
            }
        }
        return low;
    }
}

public class kiko {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        int[] piles = {7, 15, 6, 3};
        int h = 8;
        
        int ans = solution.minEatingSpeed(piles, h);
        System.out.println("Koko should eat at least " + ans + " bananas/hr.");
    }
}


/* 
 // Brute Force Method (107 test cases Accepted)
class Solution {
    // Helper method to find the maximum number of bananas in a pile.
    public int findMax(int[] piles) {
        int maxi = Integer.MIN_VALUE;
        int n = piles.length;
        // Find the maximum:
        for (int i = 0; i < n; i++) {
            maxi = Math.max(maxi, piles[i]);
        }
        return maxi;
    }

    // Helper method to calculate the total hours needed for a given eating speed.
    public int calculateTotalHours(int[] piles, int hourly) {
        int totalH = 0;
        int n = piles.length;
        // Find total hours:
        for (int i = 0; i < n; i++) {
            totalH += Math.ceil((double) piles[i] / (double) hourly);
        }
        return totalH;
    }

    // Method to find the minimum eating speed.
    public int minEatingSpeed(int[] piles, int h) {
        // Find the maximum number of bananas in a pile:
        int maxi = findMax(piles);

        // Find the minimum value of k:
        for (int i = 1; i <= maxi; i++) {
            int reqTime = calculateTotalHours(piles, i);
            if (reqTime <= h) {
                return i;
            }
        }

        // Return the maximum rate if all other rates are insufficient.
        return maxi;
    }
}

public class kiko {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        int[] piles = {7, 15, 6, 3};
        int h = 8;
        
        int ans = solution.minEatingSpeed(piles, h);
        System.out.println("Koko should eat at least " + ans + " bananas/hr.");
    }
}
*/