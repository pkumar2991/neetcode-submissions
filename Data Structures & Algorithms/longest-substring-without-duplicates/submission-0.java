class Solution {
    public int lengthOfLongestSubstring(String s) {
        if(s.isEmpty()) return 0;
        HashSet<Character> seen = new HashSet<>();
        int start = 0;
        int end = 0;
        int max = 0;
        while(end < s.length()){
            while(seen.contains(s.charAt(end))){
                seen.remove(s.charAt(start));
                start++;
            }
            seen.add(s.charAt(end));
            max = Math.max(max,(end - start + 1));
            end++;
        }
        return max;
    }
}
