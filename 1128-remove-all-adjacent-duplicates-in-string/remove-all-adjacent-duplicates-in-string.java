class Solution {
    public String removeDuplicates(String s) {
        StringBuilder ans = new StringBuilder();
       for(char ch : s.toCharArray()){
        int n = ans.length();
         if(ans.length() > 0 && ans.charAt(n-1) == ch){
            ans.deleteCharAt(n-1);
         }
         else{
            ans.append(ch);
         }
       }
       return ans.toString();
    }
}