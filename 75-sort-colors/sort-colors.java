class Solution {
    public void sortColors(int[] nums) {
       int low = 0;
       int mid = 0;
       int high = nums.length -1;
       while( mid <= high){
        if( nums[mid] == 0){
            // swap low and mid
            int temp = nums[low];
            nums[low] = nums[mid];
            nums[mid] = temp;
            low++;
            mid++;
        }
        else if(nums[mid] == 1){
            // 1 already sahi jagah mai hai to kuch mt kro mid komaage badha do
            mid++ ;
        }
        else{
            int temp = nums[mid];
            nums[mid] = nums[high];
            nums[high] = temp;
            high-- ; 
        }
        
       } 
    }
}