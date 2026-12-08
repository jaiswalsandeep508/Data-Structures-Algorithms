class Solution {
    public int majorityElement(int[] nums) {
        int ele = nums[0];
        int freq = 1;

        for(int i=1;i<nums.length;i++){
            if(nums[i] == ele) {
                freq++;
            } else {
                if(freq == 1){
                    ele = nums[i];
                } else {
                    freq--;
                }
            }
        }
        return ele;
    }    
}