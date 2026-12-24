class Solution {
    public int lengthOfLongestSubstring(String s) {
        int maxLength = Integer.MIN_VALUE;
        int left = 0;

        if(s.length() == 0) return 0;

        Set<Character> set = new HashSet<>();

        for(int right=0;right<s.length();right++){

            while (set.contains(s.charAt(right))) {
                set.remove(s.charAt(left));
                left++;
            }
            set.add(s.charAt(right));
            

            if(right-left+1>maxLength) maxLength = right-left+1;
        }

        return maxLength;
    }
}