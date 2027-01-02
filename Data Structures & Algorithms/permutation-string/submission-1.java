class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if(s1.length() > s2.length()) return false;
        
        int[] freqS1 = new int[26];
        for(int i = 0; i < s1.length(); i++){
            freqS1[s1.charAt(i)-'a']++;
        }
        for(int i = 0; i <= s2.length() - s1.length(); i++){
            int[] freqS2 = new int[26];
            for(int j = i; j < i + s1.length(); j++){
                freqS2[s2.charAt(j)-'a']++;
            }
            if(Arrays.equals(freqS1,freqS2)){
                return true;
            }
        }
        return false;
    }
}
