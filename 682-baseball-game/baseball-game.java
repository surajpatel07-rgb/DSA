class Solution {
    public int calPoints(String[] operations) {
        Stack<Integer> st = new Stack<>();
        for( int i = 0;i < operations.length; i++){
            String op = operations[i];
            if( op.equals("C")){
                st.pop();
            }
           else if( op.equals("D")){
            st.push( st.peek() * 2);
           }
           else if( op.equals("+")){
             int first = st.pop();
             int sec = st.peek();
             int sum = first + sec;
             st.push(first);
             st.push(sum);
           }
           else{
             st.push(Integer.parseInt(op));
           }
        }
        int total = 0;

        while (!st.isEmpty()) {
            total += st.pop();
        }
        return total;
    }
}