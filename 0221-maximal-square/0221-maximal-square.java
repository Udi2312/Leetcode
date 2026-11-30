class Solution {
    public int helper(char[][] matrix, int i, int j){
        if(i < 0 || j < 0) return 0;
        if(matrix[i][j] == '0') return 0;
        if(i == 0 || j == 0) return 1;
        else{
            int top = helper(matrix,i-1,j);
            int down = helper(matrix,i,j-1);
            int diag = helper(matrix,i-1,j-1);
            return 1 + Math.min(top , Math.min(down,diag));
        } 

    }
    public int maximalSquare(char[][] matrix) {
        int ans = 0;
        for(int i = 0; i<matrix.length; i++){
            for(int j = 0; j<matrix[0].length; j++){
                if(matrix[i][j] == '1') ans = Math.max(ans , helper(matrix,i,j));
            }
        }
        return ans*ans;
    }
}