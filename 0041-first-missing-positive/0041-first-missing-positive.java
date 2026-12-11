class Solution {
    public int firstMissingPositive(int[] nums) {
        int n = nums.length;

        // Step 1: Replace invalid numbers
        for(int i = 0; i < n; i++) {
            if(nums[i] <= 0 || nums[i] > n) {
                nums[i] = n + 1;
            }
        }

        // Step 2: Sign marking
        for(int i = 0; i < n; i++) {
            int num = Math.abs(nums[i]);

            if(num <= n) {
                int index = num - 1;

                if(nums[index] > 0) {
                    nums[index] = -nums[index];
                }
            }
        }

        // Step 3: Find first positive number
        for(int i = 0; i < n; i++) {
            if(nums[i] > 0) {
                return i + 1;
            }
        }

        return n + 1;
    }
}