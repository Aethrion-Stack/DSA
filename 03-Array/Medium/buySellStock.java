
   // TC 2ms
class Solution {
    public int maxProfit(int[] prices) {
        int maxPro = 0;
        int minPrice = Integer.MAX_VALUE;
        
        // Loop through the array
        for (int i = 0; i < prices.length; i++) {
            // Update the minimum price encountered so far
            minPrice = Math.min(minPrice, prices[i]);
            // Calculate and update the maximum profit
            maxPro = Math.max(maxPro, prices[i] - minPrice);
        }
        
        // Return the maximum profit
        return maxPro;
    }
}
  // TC 1ms
/* class Solution {
    public int maxProfit(int[] prices) {
        int minPrice = Integer.MAX_VALUE; // Initialize minimum price to the highest possible value
        int maxProfit = 0;                // Maximum profit starts at 0

        for (int price : prices) {
            if (price < minPrice) {
                // Found a lower price to buy
                minPrice = price;
            } else {
                // Check if selling at current price gives better profit
                maxProfit = Math.max(maxProfit, price - minPrice);
            }
        }

        return maxProfit; // Return the best profit possible
    }
} */


public class buySellStock {
    public static void main(String[] args) {
        Solution solution = new Solution();
        int arr[] = {7, 1, 5, 3, 6, 4}; // Example array
        
        // Get the maximum profit and print it
        int maxPro = solution.maxProfit(arr);
        System.out.println("Max profit is: " + maxPro);
    }
}



/*
     // Brute Force Approach


class Solution {
    public int maxProfit(int[] prices) {
        int n = prices.length;
        int maxProfit = 0;
        
        // Iterate through each day
        for (int i = 0; i < n - 1; i++) {
            // For each day, check the future days
            for (int j = i + 1; j < n; j++) {
                // Calculate the profit by selling on day j after buying on day i
                int profit = prices[j] - prices[i];
                // Update maxProfit if this profit is higher
                maxProfit = Math.max(maxProfit, profit);
            }
        }
        
        // Return the maximum profit found
        return maxProfit;
    }
}

public class buySellStock {
    public static void main(String[] args) {
        Solution solution = new Solution();
        int[] prices = {7, 1, 5, 3, 6, 4}; // Example input
        
        // Print the result
        System.out.println("Maximum Profit: " + solution.maxProfit(prices));
    }
}

 */