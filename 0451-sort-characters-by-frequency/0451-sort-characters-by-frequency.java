class Solution {
    public String frequencySort(String s) {
          int[] count = new int[256];
        for (char c : s.toCharArray()) {
            count[c]++;
        }

        StringBuilder sb = new StringBuilder();
        while (sb.length() < s.length()) {
            int maxCount = 0;
            char maxChar = 0;
            for (int i = 0; i < count.length; i++) {
                if (count[i] > maxCount) {
                    maxCount = count[i];
                    maxChar = (char) i;
                }
            }
            for (int i = 0; i < maxCount; i++) {
                sb.append(maxChar);
            }
            count[maxChar] = 0;
        }

        return sb.toString();

    }
}