class Solution {
    public boolean isValid(String s) {
        Deque<Character> st = new ArrayDeque<>();
        for( int i = 0 ;i < s.length() ; i++){
            char ch = s.charAt(i);
            if(ch == '(' || ch == '{' || ch =='['){
                st.push(ch);
            }
            // now reverse and first check the empty case
            else{
                if( st.isEmpty()){
                    return false;
                }
               char top = st.peek();
               if( (ch == ')' && top == '(') || (ch == '}' && top == '{') || (ch == ']' && top == '[')){
                 st.pop();
               } 
               else{
                 return false;
               }
            }
        }
      return  st.isEmpty();
        
    }
}