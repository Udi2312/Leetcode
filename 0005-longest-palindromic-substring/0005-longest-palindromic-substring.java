class Solution {
    public boolean check(String s, int i, int j){
        while(i<j){
            if(s.charAt(i) != s.charAt(j)) return false;
            i++;
            j--;
        }
        return true;
    }
    public String helper(String s, int i, int j, String dp[][]){
        if(i>j) return "";
        if(dp[i][j] != "") return dp[i][j];
        if(s.charAt(i) != s.charAt(j)){
            String one = helper(s,i+1,j,dp);
            String two = helper(s,i,j-1,dp);
            if(one.length() > two.length()) return dp[i][j] = one;
            else return dp[i][j] = two;
        }
        else{
            if(check(s,i,j)) return dp[i][j] = s.substring(i,j+1);
            else{
            String one = helper(s,i+1,j,dp);
            String two = helper(s,i,j-1,dp);
            if(one.length() > two.length()) return dp[i][j] = one;
            else return dp[i][j] = two;
            }
        }
    }
    public String longestPalindrome(String s) {
        String dp[][] = new String[s.length()][s.length()];
        for(String arr[] : dp) Arrays.fill(arr,"");
       return helper(s,0,s.length()-1, dp);
    }
}