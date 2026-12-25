class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()) return false;
        int size = 26;
        int[] freq = new int[size];
        for(int i = 0; i < s.length(); i++){
            freq[s.charAt(i)-'a']++;
        }
        for(int j = 0; j < t.length(); j++){
            char ch = t.charAt(j);
            freq[ch-'a']--;
            if(freq[ch-'a'] < 0) return false;
        }
        for(int k = 0; k < size; k++){
            if(freq[k] != 0) return false;
        }
        return true;
    }
}
