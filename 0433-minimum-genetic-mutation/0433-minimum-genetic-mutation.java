class Solution {
    public int minMutation(String s, String e, String[] bank) {
        int n = s.length();
        HashSet<String> bk = new HashSet<>();
        for(String se : bank) bk.add(se);
        Queue<String> q = new LinkedList<>();
        q.add(s);
        HashSet<String> vis = new HashSet<>();
        vis.add(s);
        int ans = 0;
        while(q.size() > 0){
            int N = q.size();
            while(N > 0){
                String str = q.remove();
                if(str.equals(e)) return ans;
                String a = "ACGT";
                for(char c : a.toCharArray()){
                    for(int i = 0; i<str.length(); i++){
                        if(str.charAt(i) == c) continue;
                        char[] arr = str.toCharArray();
                        arr[i] = c;
                        String nei = new String(arr);
                        if(bk.contains(nei) && !vis.contains(nei)){
                            vis.add(nei);
                            q.add(nei);
                        }
                    }
                }
            N--;
            }
            ans++;
        }
        return -1;
    }
}