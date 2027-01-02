class Solution {
    public int secondHighest(String s) {
        int fir = -1;
        int sec = -1;
        for( int i = 0; i < s.length(); i++){
           char ch = s.charAt(i);
           if(Character.isDigit(ch)){
              int num = ch - '0';
              if( num > fir){
                sec = fir;
                fir = num;
              }
              else if(num < fir && num > sec){
                sec = num;
              }
              
           }
        }
        return sec;
    }
}