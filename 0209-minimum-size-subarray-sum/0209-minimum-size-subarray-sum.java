class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int minLength = Integer.MAX_VALUE;
        int left =0;
        int right =0;
        int sum =0;
        while(right<nums.length) {
            sum+=nums[right];
            while(sum>=target && left<=right){
                minLength=Math.min(minLength,right-left+1);
                sum-=nums[left];
                left++;
            } 
            right++;
        }

        return minLength == Integer.MAX_VALUE ? 0 : minLength;
    }
}

// [2,3,1,2,4,3]
// sum=8  right =4

