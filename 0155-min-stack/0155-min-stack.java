class MinStack {
    PriorityQueue<Integer> q;
    Stack<Integer> st;
    public MinStack() {
        q = new PriorityQueue<>();
        st = new Stack<>();
    }
    
    public void push(int value) {
        st.push(value);
        q.add(value);
    }
    
    public void pop() {
        int a = st.pop();
        q.remove(a);
    }
    
    public int top() {
        return st.peek();
    }
    
    public int getMin() {
        return q.peek();
    }
}

/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack obj = new MinStack();
 * obj.push(value);
 * obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.getMin();
 */