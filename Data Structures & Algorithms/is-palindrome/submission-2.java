class Solution {
    public boolean isPalindrome(String s) {
        int start = 0;
        int end = s.length() - 1;

        while(start < end){
            char lch = s.charAt(start);
            char rch = s.charAt(end);
            if(!Character.isLetterOrDigit(lch)){
                start++;
            }else if(!Character.isLetterOrDigit(rch)){
                end--;
            }else{
                lch = Character.toLowerCase(lch);
                rch = Character.toLowerCase(rch);
                if(lch==rch){
                    start++;
                    end--;
                }else{
                    return false;
                }
            }
        }
        return true;
    }
}
