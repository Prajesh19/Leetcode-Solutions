class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int totalSurplus = 0; // Tracks net gas across the entire circle
        int currentTank = 0;  // Tracks gas from the current candidate start
        int startStation = 0; // Candidate starting index

        for (int i = 0; i < gas.length; i++) {
            int net = gas[i] - cost[i];
            totalSurplus += net;
            currentTank += net;

            // If tank drops below 0, we cannot reach station i + 1
            if (currentTank < 0) {
                startStation = i + 1; // Reset candidate to the next station
                currentTank = 0;      // Empty the tank for the new start
            }
        }

        // If overall gas >= overall cost, startStation is guaranteed to work
        return totalSurplus >= 0 ? startStation : -1;
    }
}