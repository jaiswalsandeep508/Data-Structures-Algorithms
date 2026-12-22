class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if (s1.length() > s2.length()) {
            return false;
        }
        int[] s1Frequency = new int[26];
        int[] windowFrequency = new int[26];

        for(int i=0;i<s1.length();i++){
            s1Frequency[s1.charAt(i) - 'a']++;
        }

        for (int i = 0; i < s1.length(); i++) {
            windowFrequency[s2.charAt(i) - 'a']++;
        }

        if (Arrays.equals(s1Frequency, windowFrequency)) {
            return true;
        }

        int left = 0;

        for (int right = s1.length(); right < s2.length(); right++) {

            // Remove outgoing character
            windowFrequency[s2.charAt(left) - 'a']--;

            left++;

            // Add incoming character
            windowFrequency[s2.charAt(right) - 'a']++;

            // Compare frequencies
            if (Arrays.equals(s1Frequency, windowFrequency)) {
                return true;
            }
        }

        return false;
    }
}