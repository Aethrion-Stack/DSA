class Solution04 {
    public int canCompleteCircuit(int[] gas, int[] cost) {

        int totalGas = 0;
        int totalCost = 0;

        // Compute total gas and total cost to check feasibility 
        for (int i = 0; i < gas.length; i++) {
            totalGas += gas[i];
            totalCost += cost[i];
        }

        // If overall gas is insufficient, no valid start exists
        if (totalGas < totalCost) {
            return -1;
        }

        int currentGas = 0;
        int startIndex = 0;

        // Core greedy logic
        for (int i = 0; i < gas.length; i++) {

            // Net gas after visiting station i
            currentGas += gas[i] - cost[i];

            // If net gas goes negative, this start is impossible
            // Reset start to next position and gas to zero
            if (currentGas < 0) {
                startIndex = i + 1;
                currentGas = 0;
            }
        }

        // The found index is guaranteed valid since totalGas >= totalCost
        return startIndex;
    }
}
