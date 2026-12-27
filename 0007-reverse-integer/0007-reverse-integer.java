class Solution {
    public int reverse(int x) {
        int rev = 0;
        int newNumber = Math.abs(x);

        while(newNumber > 0) {
            if (rev > Integer.MAX_VALUE / 10 || rev < Integer.MIN_VALUE / 10) {
                return 0;
            }
            rev = rev * 10 + newNumber % 10;
            newNumber = newNumber / 10;
        }
        if(x < 0) {
            rev = -rev;
        }

        return rev;
    }
}