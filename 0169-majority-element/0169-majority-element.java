class Solution {
    public int majorityElement(int[] nums) {
        Map<Integer,Integer> map = new HashMap<>();

        for(int i = 0; i<nums.length; i++){
            int frequency = map.getOrDefault(nums[i], 0)+1;
            if (frequency>nums.length/2) return nums[i];
            map.put(nums[i],frequency);
        }
        return -1;
    }
}