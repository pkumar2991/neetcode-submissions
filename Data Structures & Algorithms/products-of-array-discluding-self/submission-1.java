class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        // for every num , multiply left and right nums
        int[] product = new int[n];
        int rightProduct = 1;
        for(int i = 0; i < n; i++){
            if(i == 0){
                product[i]=1;
                continue;
            }
            product[i] = product[i-1] * nums[i-1];
        }
        for(int i = n-2; i >= 0; i--){
            rightProduct = rightProduct * nums[i+1];
            product[i] = product[i] * rightProduct;
        }
        return product;
    }
}  
