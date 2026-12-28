class Solution {
    public boolean isPalindrome(String s) {
        int left = 0;
        int right = s.length() - 1;

        while(left < right){
            char lch = s.charAt(left);
            char rch = s.charAt(right);
            if(!Character.isLetterOrDigit(lch)){
                left++;
            }else if(!Character.isLetterOrDigit(rch)){
                right--;
            }else{
                lch = Character.toLowerCase(lch);
                rch = Character.toLowerCase(rch);
                if(lch==rch){
                    left++;
                    right--;
                }else{
                    return false;
                }
            }
        }
        return true;
    }
}
