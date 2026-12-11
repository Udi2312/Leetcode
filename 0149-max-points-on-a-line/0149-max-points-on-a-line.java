class Solution {
    public int maxPoints(int[][] points) {
        if(points.length == 1) return 1;
        if(points.length == 0) return 0;
        int ans = 0;
        for(int i = 0; i<points.length; i++){
            HashMap<Double,Integer> mp = new HashMap<>();
            for(int j = 0; j<points.length; j++){
                if(i == j) continue;
                int dy = (points[j][1] - points[i][1]);
                int dx = (points[j][0] - points[i][0]);
                if(dx == 0) mp.put(Double.MAX_VALUE , mp.getOrDefault(Double.MAX_VALUE,1)+1);
                else{
                double slope =(double)dy/(double)dx;
                mp.put(slope , mp.getOrDefault(slope,1)+1);
                }
            }
            int curr = 0;
            for(int a : mp.values()) curr = Math.max(a,curr);
            ans = Math.max(ans , curr);
        }
        return ans;
    }
}