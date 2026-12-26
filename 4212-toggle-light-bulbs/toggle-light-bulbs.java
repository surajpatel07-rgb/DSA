class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashSet<Integer> st = new HashSet<>();
        for( int nums: bulbs){
          if( st.contains(nums)){
            st.remove(nums);
          }
          else{
            st.add(nums);
          }
        }
    List<Integer> ans = new ArrayList<>(st);
        Collections.sort(ans);
        return ans;
    }
}