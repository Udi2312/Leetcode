class Solution {
    public int evalRPN(String[] tokens) {
        Stack<String> st = new Stack<>();
        for(String s : tokens){
            if(s.equals("+") || s.equals("-") || s.equals("*") || s.equals("/")){
                int one = Integer.parseInt(st.pop());
                int two = Integer.parseInt(st.pop());
                int res = 0;
                if(s.equals("+")) res = two + one;
                if(s.equals("-")) res = two - one;
                if(s.equals("*")) res = two * one;
                if(s.equals("/")) res = two / one;
                st.push(res + "");
            }
            else{
                st.push(s);
            }
    }
        return Integer.parseInt(st.pop());
}
}