class Solution {
    public int helper(int[][] arr, int i, int j, int m, int n, int[][] dp){
        if(i == m && j == n){
            if(arr[i][j] == 1) return 0;
            return 1;
        }
        if(i > m || j > n) return 0;
        if(arr[i][j] == 1) return 0;
        if(dp[i][j] != -1) return dp[i][j];
        return dp[i][j] = helper(arr,i+1,j,m,n,dp) + helper(arr,i,j+1,m,n,dp);
    }
    public int uniquePathsWithObstacles(int[][] arr) {
        int dp[][] = new int[arr.length][arr[0].length];
        for(int a[] : dp) Arrays.fill(a,-1);
        return helper(arr , 0 , 0, arr.length-1, arr[0].length-1, dp);
    }
}