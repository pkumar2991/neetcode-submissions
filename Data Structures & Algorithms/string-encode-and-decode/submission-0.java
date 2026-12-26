class Solution {

    public String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();
        for(String str : strs){
            int length = str.length();
            sb.append(length).append("#").append(str);
        }
        return sb.toString();
    }

    public List<String> decode(String str) {
        List<String> result = new ArrayList<>();
        int index = 0;
        while(index < str.length()){
            int delimiterIndex = str.indexOf('#',index);
            int strLen = Integer.valueOf(str.substring(index,delimiterIndex));// length
            // Read string
            int start = delimiterIndex + 1;
            int end = start + strLen;

            result.add(str.substring(start,end));

            index = end;
        }
        return result;
    }
}
