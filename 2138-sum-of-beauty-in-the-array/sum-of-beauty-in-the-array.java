class Solution {
    public int sumOfBeauties(int[] nums) {
        int n = nums.length;
        int[] leftmax = new int[n];
        int[] rightmin = new int[n];
        
        // left max
        leftmax[0] = nums[0];
        for(int i = 1; i < n; i++){
            leftmax[i] = Math.max(leftmax[i-1],nums[i]);
        }
        // right min
        rightmin[n-1] = nums[n-1];
        for(int i = n-2; i >= 0; i--){
            rightmin[i] = Math.min(rightmin[i+1],nums[i]);
        }
        int beauty = 0;
        for( int i = 1; i < n-1; i++){
            if(nums[i] > leftmax[i-1] && nums[i] < rightmin[i+1]){
                beauty +=2;
            }
            else if( nums[i] > nums[i-1] && nums[i] < nums[i+1]){
                beauty += 1;
            }
        }
        return beauty;
    }
}