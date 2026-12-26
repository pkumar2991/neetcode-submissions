class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        // for every num , multiply left and right nums
        int[] rightPrefixMul = new int[n];
        int[] leftPrefixMul = new int[n];
        // left prefix
        for(int i = 0; i < n; i++){
            if(i == 0){
                leftPrefixMul[i]=1;
                continue;
            }
            leftPrefixMul[i] = leftPrefixMul[i-1] * nums[i-1];
        }
        // right prefix
        for(int i = n-1; i >= 0; i--){
            if(i == n-1){
                rightPrefixMul[i] = 1;
                continue;
            }
            rightPrefixMul[i] = rightPrefixMul[i+1] * nums[i+1];
        }
        int[] product = new int[n];

        for(int i = 0; i < n; i++){
            product[i] = leftPrefixMul[i] * rightPrefixMul[i];
        }
        return product;
    }
}  
