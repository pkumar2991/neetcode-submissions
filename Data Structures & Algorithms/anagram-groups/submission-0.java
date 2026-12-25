class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> result = new ArrayList<>();
        HashMap<String, List<String>> map = new HashMap<>();
        
        for(String str : strs){
            int[] charFreq = new int[26];
            for(int i = 0; i < str.length(); i++){
                charFreq[str.charAt(i)-'a']++;
            }
            String key = Arrays.toString(charFreq);
            List<String> list = map.getOrDefault(key, new ArrayList<String>());
            list.add(str);
            map.put(key,list);
        }
        for(List<String> value : map.values()){
            result.add(value);
        }
        return result;
    }
}
