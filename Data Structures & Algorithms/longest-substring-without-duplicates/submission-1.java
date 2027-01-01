class Solution {
    public int lengthOfLongestSubstring(String s) {
        int max = 0;
        HashMap<Character,Integer> map = new HashMap<>();
        int start=0;
        int end=0;
        while(end < s.length()){
            if(map.containsKey(s.charAt(end))){
                int prev = map.get(s.charAt(end));
                start = Math.max(start, prev + 1);
            }
            map.put(s.charAt(end),end);
            max = Math.max(max,(end - start)+1);
            end++;
        }
        return max;
    }
}
