class Solution {
    public boolean backspaceCompare(String s, String t) {
        Deque<Character> m = new ArrayDeque<>();
        Deque<Character> n = new ArrayDeque<>();
        // this is for m nigga
        for( int i = 0; i < s.length() ; i++){
            char ch = s.charAt(i);
            if(ch =='#'){
                if(!m.isEmpty()){
                    m.pop();
                }
            }
            else{
                m.push(ch);
            }
            
        }
        // this one is for n nig
        for(int i = 0 ; i < t.length(); i++){
            char ch = t.charAt(i);
            if( ch == '#'){
                if(!n.isEmpty()){
                    n.pop();
                }
            }
            else{
                n.push(ch);
            }
        }
        return new ArrayList<>(m).equals(new ArrayList<>(n));
    }
}