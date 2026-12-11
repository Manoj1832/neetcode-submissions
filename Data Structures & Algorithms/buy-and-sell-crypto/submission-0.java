class Solution {
    public int maxProfit(int[] prices) {
        int max = 0;
        int buy_price = prices[0];

        for(int i : prices){
            if(i < buy_price){
                buy_price = i;
            }
            max = Math.max(max,i-buy_price);
        }
        return max;
    }
}
