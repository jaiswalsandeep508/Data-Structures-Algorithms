class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> answer = new ArrayList<>();

        if(s.length()<p.length()) return answer;

        int[] pFrequency = new int[26];
        int[] windowFrequency = new int[26];

        for(int i=0;i<p.length();i++){
            pFrequency[p.charAt(i) - 'a']++;
        }

        for(int i=0;i<p.length();i++){
            windowFrequency[s.charAt(i)-'a']++;
        }

        if(Arrays.equals(pFrequency,windowFrequency)) answer.add(0);

        int left =0;

        for(int right=p.length();right<s.length();right++) {
            windowFrequency[s.charAt(left)-'a']--;
            left++;

            windowFrequency[s.charAt(right)-'a']++;

            if(Arrays.equals(pFrequency,windowFrequency)) answer.add(left);
        }

        return answer;
    }
}