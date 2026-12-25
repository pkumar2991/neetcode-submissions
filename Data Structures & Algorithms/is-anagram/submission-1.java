class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()) return false;
        int size = 26;
        int[] freq = new int[size];
        for(int i = 0; i < s.length(); i++){
            freq[s.charAt(i)-'a']++;
            freq[t.charAt(i)-'a']--;
        }
        for(int k = 0; k < size; k++){
            if(freq[k] != 0) return false;
        }
        return true;
    }
}
