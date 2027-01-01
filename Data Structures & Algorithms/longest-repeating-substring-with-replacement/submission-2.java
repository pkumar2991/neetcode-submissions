class Solution {
    public int characterReplacement(String s, int k) {
        int[] freq=new int[26];
        int max = 0;
        int start = 0;
        int end = 0;
        int maxFreq = 0;
        while(end < s.length()){
            int current = end - start + 1;
            int index = s.charAt(end)-'A';
            freq[index]++;
            maxFreq = Math.max(maxFreq,freq[index]);
            while(current - maxFreq > k){
                freq[s.charAt(start)-'A']--;
                start++;
                current = end - start + 1;
            }
            max = Math.max(max,current);
            end++;
        }
        
        return max;
    }
}
