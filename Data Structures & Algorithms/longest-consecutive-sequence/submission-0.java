class Solution {
    public int longestConsecutive(int[] nums) {
        int maxLen = 0;
        HashSet<Integer> set = new HashSet<>();
        for(int num : nums){
            set.add(num);
        }
        for(int val : set){
            int current = val;
            int count = 1;
            if(!set.contains(current-1)){
                while(set.contains(current+1)){
                    count++;
                    current++;
                }
            }
            maxLen = Math.max(maxLen,count);
        }
        return maxLen;
    }
}
