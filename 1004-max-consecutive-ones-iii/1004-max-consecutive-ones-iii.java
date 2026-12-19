class Solution {
    public int longestOnes(int[] nums, int k) {
        int currentCount=0;
        int left=0;
        int right=0;
        int flip =k;
        int maxLength = 0;

        while(right<nums.length){
            if(nums[right]==1){
                currentCount++;
                right++;
            } else if(nums[right]==0 && flip>0){
                currentCount++;
                flip--;
                right++;
            }  else{
                if(nums[left] == 0) {
                    flip++;    
                } 
                left++;
                currentCount--;
            } maxLength = Math.max(maxLength, currentCount);
        }

        return maxLength;
    }
}