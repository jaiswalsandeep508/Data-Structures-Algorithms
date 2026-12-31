class Solution {
    public boolean isPalindrome(String s) {
        s = s.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        int left = 0;
        int right = s.length() - 1;
        return isPalindromecheck(s,left,right);
    }

    public boolean isPalindromecheck(String s, int left, int right) {

        if(left>=right) {
            return true;
        }

        if(s.charAt(left) != s.charAt(right)) return false;

        return isPalindromecheck(s,left+1,right-1);

        
    } 
}