class Solution {
    public int maxProfit(int[] prices) {
        int n=prices.length;
        int i=0,j=i+1;
        int res=0;
        while(j<n){
            if(prices[i]>prices[j]){
                i=j;
                j=i+1;
            }else if(prices[j]>prices[i]){
                int profit=prices[j]-prices[i];
                if(profit>res){
                    res=profit;
                }
                j++;
            }else{
                j++;
            }
        }
        return res;
    }
}
