class Solution {
    public boolean helper(String s, List<String> d, int i, Boolean dp[]){
       if(i == s.length()) return true;
       if(dp[i] != null) return dp[i];
       for(int j = i+1; j<= s.length(); j++){
        String sub = s.substring(i,j);
        if(d.contains(sub)) if(helper(s,d,j,dp)) return dp[i] = true;
       }
       return dp[i] = false;
    }
    public boolean wordBreak(String s, List<String> wordDict) {
        Boolean dp[] = new Boolean[s.length()];
        return helper(s,wordDict,0,dp);
    }
}