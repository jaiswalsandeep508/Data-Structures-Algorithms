class Solution {
    public String reverseWords(String s) {

        s = s.trim();

        StringBuilder sb = new StringBuilder();

        int i = s.length() - 1;

        while (i >= 0) {

            // Skip multiple spaces
            while (i >= 0 && s.charAt(i) == ' ') {
                i--;
            }

            // Extract a complete word
            int end = i;

            while (i >= 0 && s.charAt(i) != ' ') {
                i--;
            }

            // Append word to StringBuilder
            if (end >= 0) {
                sb.append(s.substring(i + 1, end + 1));
                sb.append(" ");
            }
        }

        // Remove last extra space
        if (sb.length() > 0) {
            sb.setLength(sb.length() - 1);
        }

        return sb.toString();
    }
}