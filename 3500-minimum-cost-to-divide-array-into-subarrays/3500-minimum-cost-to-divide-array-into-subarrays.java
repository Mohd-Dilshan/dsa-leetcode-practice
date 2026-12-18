// class Solution {
//     int n;
//     long[] memo = new long[1001];

//     private long solve(int l, int k, long[] prefixNums, long[] prefixCost) {

//         if (l == n) {
//             return 0;
//         }

//         if (memo[l] != -1) {
//             return memo[l];
//         }

//         long best = Long.MAX_VALUE;

//         long costBeforeStart  = (l > 0) ? prefixCost[l - 1] : 0;
//         long remainingCostSum = prefixCost[n - 1] - costBeforeStart; //[l...n-1] ka cost sum milgaya

//         for (int r = l; r < n; r++) {
//             long subarrayCostSum = prefixCost[r] - costBeforeStart; //l...r ka cost sum

//             //current subarray l...r = X+Y
//             long currSubArrayCost = (prefixNums[r] * subarrayCostSum) + (k * remainingCostSum);

//             best = Math.min(best, currSubArrayCost + solve(r + 1, k, prefixNums, prefixCost));
//         }

//         return memo[l] = best;
//     }

//     public long minimumCost(int[] nums, int[] cost, int k) {
//         n = nums.length;

//         long[] prefixNums = new long[n];
//         long[] prefixCost = new long[n];

//         prefixNums[0] = nums[0];
//         prefixCost[0] = cost[0];

//         for (int i = 1; i < n; i++) {
//             prefixNums[i] = prefixNums[i - 1] + nums[i];
//             prefixCost[i] = prefixCost[i - 1] + cost[i];
//         }

//         Arrays.fill(memo, -1);

//         return solve(0, k, prefixNums, prefixCost);
//     }
// }

class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;

        long[] prefixNums = new long[n];
        long[] prefixCost = new long[n];

        prefixNums[0] = nums[0];
        prefixCost[0] = cost[0];
        for (int i = 1; i < n; i++) {
            prefixNums[i] = prefixNums[i - 1] + nums[i];
            prefixCost[i] = prefixCost[i - 1] + cost[i];
        }

        long[] dp = new long[n + 1];
        dp[n] = 0; //base case

        for (int l = n - 1; l >= 0; l--) {

            long costBeforeStart  = (l > 0) ? prefixCost[l - 1] : 0;
            long remainingCostSum = prefixCost[n - 1] - costBeforeStart;

            long best = Long.MAX_VALUE;
            for (int r = l; r < n; r++) {
                long subarrayCostSum = prefixCost[r] - costBeforeStart;

                long currentCost = prefixNums[r] * subarrayCostSum + k * remainingCostSum;

                best = Math.min(best, currentCost + dp[r + 1]); //solve(r+1)
            }
            dp[l] = best;
        }

        return dp[0]; //solve(0)
    }
}