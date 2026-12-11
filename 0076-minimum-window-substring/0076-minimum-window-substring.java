class Solution {
    public String minWindow(String s, String t) {
        String ans = "";
        int i = 0;
        int j = 0;
        int count = t.length();
        int winsize = Integer.MAX_VALUE; 
        HashMap<Character, Integer> mp = new HashMap<>();
        for(char c : t.toCharArray()){
            mp.put(c , mp.getOrDefault(c,0)+1);
        }
        while(j < s.length()){
            char c = s.charAt(j);
            if(mp.containsKey(c) && mp.get(c) > 0){
                mp.put(c,mp.get(c)-1);
                count--;
            }
            else{
                mp.put(c , mp.getOrDefault(c,0)-1);
            }
            while(count == 0){
                if(j-i+1 < winsize){
                ans = s.substring(i,j+1);
                winsize = j-i+1;
                }
                char r = s.charAt(i);
                mp.put(r,mp.get(r)+1);
                if(mp.get(r) > 0){
                    count++;
                }
                i++;
            }
            j++;
        }
        return ans;
    }
}