class Solution {
   public int helper(int[] prices, int i, int k, int canbuy, int dp[][][]){
        if(i == prices.length || k == 0) return 0;
        if(dp[i][k][canbuy] != -1) return dp[i][k][canbuy];
        if(canbuy == 0){
            return dp[i][k][canbuy] = Math.max(-prices[i] + helper(prices , i+1, k, 1,dp) , helper(prices, i+1, k, 0,dp));
        }
        else{
            return dp[i][k][canbuy] = Math.max(prices[i] + helper(prices , i+1, k-1, 0,dp) , helper(prices , i+1, k, 1,dp));
        }
    }
    public int maxProfit(int k, int[] prices) {
        int dp[][][] = new int[prices.length+1][k+1][3];
        for(int arr[][] : dp){
            for(int a[] : arr) Arrays.fill(a,-1);
        }
        return helper(prices , 0, k, 0,dp);
    }
}