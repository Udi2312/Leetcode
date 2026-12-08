class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        String dis = "abcdefghijklmnopqrstuvwxyz";
        HashSet<String> st = new HashSet<>();
        for(String s : wordList) st.add(s);
        HashSet<String> vis = new HashSet<>();
        vis.add(beginWord);
        Queue<String> q = new LinkedList<>();
        q.add(beginWord);
        int ans = 1;
        while(q.size() > 0){
            int N = q.size();
            while(N > 0){
                String str = q.remove();
                if(str.equals(endWord)) return ans;
                for(char c : dis.toCharArray()){
                    for(int i = 0; i<str.length(); i++){
                        if(str.charAt(i) == c) continue;
                        char arr[] = str.toCharArray();
                        arr[i] = c;
                        String s = new String(arr);
                        if(st.contains(s) && !vis.contains(s)){
                            vis.add(s);
                            q.add(s);
                        }
                    }
                }
                N--;
            }
            ans++;
        }
        return 0;
    }
}