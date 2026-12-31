class Solution {
    public int maxProfit(int[] prices) {
        int n = prices.length;
        int maxProfit = 0;

        if(n == 1) return maxProfit;
        int minPrice = prices[0];
       
        int left = 0; // buying pointer
        int right = 1; // selling pointer

        while (right < n){
            if(prices[right] < prices[left]){
                minPrice = prices[right];
                left=right;
            }else{
                maxProfit = Math.max(maxProfit,(prices[right] - minPrice));
            }
            right++;
        }
        return maxProfit;
    }
}
