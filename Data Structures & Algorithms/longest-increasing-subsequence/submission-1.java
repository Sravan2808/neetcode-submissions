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
        // dp = new int[nums.length][nums.length+1];   
        // for(int[] row : dp) Arrays.fill(row,-1);
        // return solve(0,-1,nums);

        // Tabulation
        dp = new int[nums.length+1][nums.length+1];
        for(int ind = nums.length-1;ind>=0;ind--){
            for(int prev = ind-1;prev>=-1;prev--){
                int len = 0+dp[ind+1][prev+1];

                if(prev==-1 || nums[ind]>nums[prev]){
                    len = Math.max(len,1+dp[ind+1][ind+1]);
                }
                dp[ind][prev+1] = len;
            }
        }
        return dp[0][-1+1];
    }
}
