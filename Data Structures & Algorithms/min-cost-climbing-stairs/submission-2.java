class Solution {
    public int minCostClimbingStairs(int[] cost) {
        int n = cost.length;
        // Track only the last two minimum costs instead of allocating an O(n) array
        int twoStepsBack = 0;
        int oneStepBack = 0;

        for (int i = 2; i <= n; i++) {
            int currentCost = Math.min(twoStepsBack + cost[i - 2], oneStepBack + cost[i - 1]);
            twoStepsBack = oneStepBack;
            oneStepBack = currentCost;
        }

        return oneStepBack;
    }
}