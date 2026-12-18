import java.util.Arrays;

class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] prefNums = new long[n + 1];
        long[] prefCost = new long[n + 1];

        for (int i = 0; i < n; i++) {
            prefNums[i + 1] = prefNums[i] + nums[i];
            prefCost[i + 1] = prefCost[i] + cost[i];
        }

        long totalCost = prefCost[n];
        long[] dp = new long[n + 1];
        Arrays.fill(dp, Long.MAX_VALUE);
        dp[0] = 0;

        for (int r = 1; r <= n; r++) {
            for (int l = 0; l < r; l++) {
                long currentSubarrayCost = prefNums[r] * (prefCost[r] - prefCost[l]);
                long futureShiftPenalty = (long) k * (totalCost - prefCost[l]);
                dp[r] = Math.min(dp[r], dp[l] + currentSubarrayCost + futureShiftPenalty);
            }
        }

        return dp[n];
    }
}