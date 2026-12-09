    class MedianFinder {
        PriorityQueue<Integer> max;
        PriorityQueue<Integer> min;
        public MedianFinder() {
            max = new PriorityQueue<>(Collections.reverseOrder());
            min = new PriorityQueue<>();
        }
        
        public void addNum(int num) {
            if(max.size() == 0) max.add(num);
            else{
                if(num > max.peek()) min.add(num);
                else max.add(num);
            }
            if(max.size() > min.size() + 1) min.add(max.remove());
            if(min.size() > max.size()) max.add(min.remove());
        }
        
        public double findMedian() {
            if(max.size() == min.size()) return (double)(max.peek() + min.peek())/2;
            else return (double)max.peek();
        }
    }

    /**
    * Your MedianFinder object will be instantiated and called as such:
    * MedianFinder obj = new MedianFinder();
    * obj.addNum(num);
    * double param_2 = obj.findMedian();
    */