class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if(s1.length() > s2.length()) return false;
        int start = 0;
        int end = 0;
        int[] freqS1 = new int[26];
        for(int i = 0; i < s1.length(); i++){
            freqS1[s1.charAt(i)-'a']++;
        }
        int[] freqS2 = new int[26];
        while(end < s2.length()){
            freqS2[s2.charAt(end)-'a']++;
            if(end - start + 1 == s1.length()){
                if(Arrays.equals(freqS1,freqS2)){
                    return true;
                }else{
                    freqS2[s2.charAt(start)-'a']--;
                    start++;
                }
            }
            end++;
        }
        return false;
    }
}
