class Solution {
    private int[][] dp;
    private int solve(int idx,int prev_idx,int nums[]){

        // BaseCase
        if(idx==nums.length) return 0;

        if(dp[idx][prev_idx+1]!=-1) return dp[idx][prev_idx+1];

        // Not pick
        int len = 0+solve(idx+1,prev_idx,nums);

        // pick
        if(prev_idx==-1 || nums[idx]>nums[prev_idx])
            len = Math.max(len,1+solve(idx+1,idx,nums));

        return dp[idx][prev_idx+1] = len;
    }
    public int lengthOfLIS(int[] nums) {
        dp = new int[nums.length][nums.length+1];   
        for(int[] row : dp) Arrays.fill(row,-1);
        return solve(0,-1,nums);
    }
}
