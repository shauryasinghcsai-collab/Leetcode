import java.util.Arrays;

class Solution {
    private long[][] dp;
    private long[] prefixNums;
    private long[] prefixCost;
    private int n;
    private int k;

    public long minimumCost(int[] nums, int[] cost, int k) {
        this.n = nums.length;
        this.k = k;
        this.prefixNums = new long[n];
        this.prefixCost = new long[n];

        prefixNums[0] = nums[0];
        prefixCost[0] = cost[0];

        for (int i = 1; i < n; i++) {
            prefixNums[i] = prefixNums[i - 1] + nums[i];
            prefixCost[i] = prefixCost[i - 1] + cost[i];
        }

        long[] memo = new long[n];
        Arrays.fill(memo, -1L);

        return solve(0, memo);
    }

    private long solve(int l, long[] memo) {
        if (l == n) {
            return 0;
        }
        if (memo[l] != -1L) {
            return memo[l];
        }

        long best = Long.MAX_VALUE;
        long costBeforeStart = (l > 0) ? prefixCost[l - 1] : 0;
        long remainingCostSum = prefixCost[n - 1] - costBeforeStart;

        for (int r = l; r < n; r++) {
            long subCostSum = prefixCost[r] - costBeforeStart;
            long currentSplitCost = prefixNums[r] * subCostSum + (long) k * remainingCostSum;
            long nextCost = solve(r + 1, memo);

            if (nextCost != Long.MAX_VALUE) {
                best = Math.min(best, currentSplitCost + nextCost);
            }
        }

        return memo[l] = best;
    }
}