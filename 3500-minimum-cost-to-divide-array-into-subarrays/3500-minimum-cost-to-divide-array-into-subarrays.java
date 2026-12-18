import java.util.Arrays;

class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        
        // 1-indexed prefix sums using long to prevent overflow
        long[] prefNums = new long[n + 1];
        long[] prefCost = new long[n + 1];
        
        for (int i = 0; i < n; i++) {
            prefNums[i + 1] = prefNums[i] + nums[i];
            prefCost[i + 1] = prefCost[i] + cost[i];
        }
        
        long[] dp = new long[n + 1];
        Arrays.fill(dp, Long.MAX_VALUE);
        dp[0] = 0;
        
        long totalCostSum = prefCost[n];
        
        // Compute minimum cost for each prefix length r
        for (int r = 1; r <= n; r++) {
            for (int j = 0; j < r; j++) {
                long subarrayCostSum = prefCost[r] - prefCost[j];
                long remainingCostSum = totalCostSum - prefCost[j];
                
                long currentCost = dp[j] + (prefNums[r] * subarrayCostSum) + ((long) k * remainingCostSum);
                dp[r] = Math.min(dp[r], currentCost);
            }
        }
        
        return dp[n];
    }
}
