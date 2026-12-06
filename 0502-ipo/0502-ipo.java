class Solution {
    public int findMaximizedCapital(int k, int w, int[] profits, int[] capital) {
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        int[][] arr = new int[profits.length][2];
        for(int i = 0; i<profits.length; i++){
            arr[i][0] = capital[i];
            arr[i][1] = profits[i];
        }
        Arrays.sort(arr , (a,b) -> Integer.compare(a[0] , b[0]));
        int i = 0;
        while(k > 0){
            while(i < profits.length && arr[i][0] <= w){
                pq.add(arr[i][1]);
                i++;
            }
            if(pq.size() == 0) break; 
                w += pq.remove();
                k--;
            }
        return w;
        }
    }
