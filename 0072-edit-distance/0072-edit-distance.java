class Solution {
    public int helper(String a, String b, int i, int j, int dp[][]){
        if(i == a.length()) return b.length()-j;
        if(j == b.length()) return a.length()-i;
        if(dp[i][j] != -1) return dp[i][j];
        if(a.charAt(i) == b.charAt(j)){
            return dp[i][j]= helper(a,b,i+1,j+1,dp);
        }
        else{
            int insert =1+ helper(a,b,i,j+1,dp);
            int delete =1+ helper(a,b,i+1,j,dp);
            int replace =1+ helper(a,b,i+1,j+1,dp);
            return dp[i][j] = Math.min(insert,Math.min(delete,replace));
        }
    }
    public int minDistance(String a, String b) {
        int dp[][] = new int[a.length()+1][b.length()+1];
        for(int arr[] : dp) Arrays.fill(arr,-1);
        return helper(a,b,0,0,dp);
    }
}