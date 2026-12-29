class Solution {
    public int maxProfit(int[] prices) {
        int profit=0;
        int bi=0;
        for(int i=1;i<prices.length;i++){
            int si=i;
            if(prices[si]>prices[bi]){
                profit=Math.max(profit,prices[si]-prices[bi]);
            }else if(prices[si]<prices[bi]){
                bi=si;
            }
        }
        return profit;
    }
}
