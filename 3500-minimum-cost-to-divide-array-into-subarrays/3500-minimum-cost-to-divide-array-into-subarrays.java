class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        
        // Prefix sum arrays (1-indexed for clean range queries)
        long[] prefixNums = new long[n + 1];
        long[] prefixCost = new long[n + 1];
        
        for (int i = 0; i < n; i++) {
            prefixNums[i + 1] = prefixNums[i] + nums[i];
            prefixCost[i + 1] = prefixCost[i] + cost[i];
        }
        
        // dp[l] = minimum cost to partition subarray nums[l..n-1]
        long[] dp = new long[n + 1];
        dp[n] = 0; // Base case: empty suffix has 0 cost
        
        long totalCostSum = prefixCost[n];
        
        // Fill DP table backwards from n-1 to 0
        for (int l = n - 1; l >= 0; l--) {
            dp[l] = Long.MAX_VALUE;
            
            // Extra penalty added by starting a new subarray at index l
            long kContribution = (long) k * (totalCostSum - prefixCost[l]);
            
            for (int r = l; r < n; r++) {
                long subarrayCostSum = prefixCost[r + 1] - prefixCost[l];
                long currentCost = prefixNums[r + 1] * subarrayCostSum + kContribution + dp[r + 1];
                
                if (currentCost < dp[l]) {
                    dp[l] = currentCost;
                }
            }
        }
        
        return dp[0];
    }
}