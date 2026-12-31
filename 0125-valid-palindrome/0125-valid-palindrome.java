class Solution {
    public boolean isPalindrome(String s) {
        s = s.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        int left = 0;
        int right = s.length() - 1;
        return isPalindromecheck(s,left,right,true);
    }

    public boolean isPalindromecheck(String s, int left, int right,boolean flag) {

        if(left>right || !flag) {
            return flag;
        }

        if(s.charAt(left) != s.charAt(right)) flag = false;

        return isPalindromecheck(s,left+1,right-1,flag);

        
    } 
}