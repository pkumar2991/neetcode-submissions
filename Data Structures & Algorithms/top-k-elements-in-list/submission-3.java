class Solution {
    public  static  int[] topKFrequent(int[] nums, int k) {
        int[] result = new int[k];
        // Number of buckets
        List<Integer>[] buckets = new List[nums.length + 1];
        for (int i = 0; i < buckets.length; i++) {
            buckets[i] = new ArrayList<>();
        }
        Map<Integer,Integer> freqMap = Arrays.stream(nums)
                .boxed()
                .collect(Collectors.toMap(
                        Function.identity(),
                        n -> 1,
                        Integer::sum
                ));
        // distribute element to bucket- freq as key and element as value
        for(Map.Entry<Integer,Integer> entry : freqMap.entrySet()){
            int index = entry.getValue();
            List<Integer> bucketContent = buckets[index];
            bucketContent.add(entry.getKey());
        }
        // Traverse bucket to find the answer in reverse order
        int count = 0;
        for(int i = nums.length; i >= 0; i--){
            if(buckets[i].size() > 0 ){
                for(int elt : buckets[i]){
                    if(k == count) return result;
                    result[count]= elt;
                    count++;
                }

            }
        }
        return result;

    }
}
