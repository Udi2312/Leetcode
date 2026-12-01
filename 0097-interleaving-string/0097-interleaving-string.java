class Solution {
    public boolean helper(String s1, String s2, String s3, int i, int j, int k,int dp[][][]){
        if(i == s1.length() && j == s2.length() && k == s3.length()) return true;
        if(k >= s3.length()) return false;
        if(dp[i][j][k] != -1) return dp[i][j][k] == 1;
        boolean ans = false;
        if(i < s1.length() && s1.charAt(i) == s3.charAt(k)) ans = helper(s1,s2,s3,i+1,j,k+1,dp);
        if(ans == true){
           dp[i][j][k] = 1;
           return ans;
        }
        if(j < s2.length() && s2.charAt(j) == s3.charAt(k)) ans = helper(s1,s2,s3,i,j+1,k+1,dp);
        if(ans){
            dp[i][j][k] = 1;
            return ans;
        }
        else{
            dp[i][j][k] = 0;
            return ans;
        }
    }
    public boolean isInterleave(String s1, String s2, String s3) {
        if(s1.length() + s2.length() != s3.length()) return false;
        int dp[][][] = new int[s1.length()+1][s2.length()+1][s3.length()+1];
        for(int arr[][] : dp){
            for(int a[] : arr) Arrays.fill(a,-1);
        }
        return helper(s1,s2,s3,0,0,0,dp);
    }
}