class Solution {
    public static boolean func(int nums[], int sum, int idx, int cs, Boolean[][] dp) {
        //DP SOLUTION REVISE IT AGAIN AGAIN
        if (cs == sum)
            return true;
        if (idx == nums.length)
            return false;
        if (dp[idx][cs] != null)
            return dp[idx][cs];
        if (nums[idx] + cs <= sum) {
            return dp[idx][cs] = func(nums, sum, idx + 1, cs, dp) || func(nums, sum, idx + 1, cs + nums[idx], dp);
        } else {
            return dp[idx][cs] = func(nums, sum, idx + 1, cs, dp);
        }
    }

    public boolean canPartition(int[] nums) {
        int sum = 0;
        for (int i : nums) {
            sum += i;
        }
        if (sum % 2 != 0)
            return false;
        Boolean dp[][] = new Boolean[nums.length + 1][(sum / 2) + 1];
        return func(nums, sum / 2, 0, 0, dp);
    }
}