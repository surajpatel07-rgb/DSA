class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashMap<Integer,Integer> st = new HashMap<>();
        for( int nums: bulbs){
            st.put(nums,st.getOrDefault(nums,0) + 1);
        }
        List<Integer> ans = new ArrayList<>();
        for( int key : st.keySet()){
            if( st.get(key) % 2 != 0){
                ans.add(key);
            }
        }
        Collections.sort(ans);
        return ans;
    }
}