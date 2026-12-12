class Solution {
    private int dp[][];
    private int solve(int i,int j,String word1,String word2){
        // Base Case
        if(i<0) return j+1; 
        if(j<0) return i+1;

        if(dp[i][j]!=-1) return dp[i][j];

        // If Character are Equals
        if(word1.charAt(i)==word2.charAt(j))
            return dp[i][j] = 0+solve(i-1,j-1,word1,word2);
        // Try All Possibles
        return dp[i][j] = 1+Math.min(solve(i-1,j,word1,word2),
        Math.min(solve(i,j-1,word1,word2),solve(i-1,j-1,word1,word2)));
    }
    public int minDistance(String word1, String word2) {
        int n = word1.length();
        int m = word2.length();
        dp = new int[n][m];
        for(int[] row : dp) Arrays.fill(row,-1);
        return solve(n-1,m-1,word1,word2);
    }
}
