class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int minLength = Integer.MAX_VALUE;
        int left = 0;
        int right = 0;
        int sum = 0;

        while (right < nums.length || sum >= target) {
            if (right < nums.length && sum < target) {
                sum += nums[right];
                right++;
            } else {
                minLength = Math.min(minLength, right - left);
                sum -= nums[left];
                left++;
            }
        }

        return minLength == Integer.MAX_VALUE ? 0 : minLength;
    }
}