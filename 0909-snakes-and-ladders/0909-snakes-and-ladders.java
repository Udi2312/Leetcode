class Solution {
    class Pair{
        int r;
        int c;
        Pair(int r, int c){
            this.r = r;
            this.c = c;
        }
    }
    public Pair getCoor(int val, int n){
        int rt = (val-1)/n;
        int rb = n-1 - rt;
        int col = (val-1)%n;
        if((n % 2 == 0 && rb % 2 == 0 ) || (n%2 == 1 && rb % 2 == 1)) col = n-1-col;
        return new Pair(rb,col);
    }
    public int snakesAndLadders(int[][] board) {
        int n = board.length;
        boolean[][] vis = new boolean[n][n];
        Queue<Integer> q = new LinkedList<>();
        q.add(1);
        vis[n-1][0] = true;
        int ans = 0;
        while(q.size() > 0){
            int N = q.size();
            while(N > 0){
              int front = q.remove();
              if(front == n*n) return ans;
              for(int i = 1; i<=6; i++){
                if(front + i > n*n) break;
                int val = front+i;
                Pair coor = getCoor(val,n);
                int r = coor.r;
                int c = coor.c;
                if(vis[r][c]) continue;
                vis[r][c] = true;
                 if(board[r][c] == -1) q.add(val);
                else q.add(board[r][c]);
              }
              N--;
            }
            ans++;
        }
        return -1;
    }
}