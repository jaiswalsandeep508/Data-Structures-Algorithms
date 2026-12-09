class Solution {
    public int missingNumber(int[] nums) {

        int result = 0;

        // XOR complete range
        for (int i = 0; i <= nums.length; i++) {
            result = result ^ i;
        }

        // XOR array elements
        for (int i = 0; i < nums.length; i++) {
            result = result ^ nums[i];
        }

        return result;
    }
}