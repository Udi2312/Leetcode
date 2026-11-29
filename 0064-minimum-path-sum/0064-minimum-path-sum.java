class Solution {
    public int helper(int[][] grid ,int i, int j, int m, int n, int dp[][]){
        if(i == m && j == n) return grid[m][n];
        if(i > m || j > n) return Integer.MAX_VALUE;
        if(dp[i][j] != -1) return dp[i][j];
        return dp[i][j] = grid[i][j] + Math.min(helper(grid,i+1,j,m,n, dp) , helper(grid,i,j+1,m,n,dp));
    }
    public int minPathSum(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int dp[][] = new int[m+1][n+1];
        for(int arr[] : dp) Arrays.fill(arr,-1);
        return helper(grid,0,0,m-1,n-1, dp);
    }
}