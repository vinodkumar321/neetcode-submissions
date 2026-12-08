class Solution {
    public int maxProfit(int[] prices) {
        int len,minSoFar,maxSoFar,profit;
        len = prices.length;
        minSoFar = prices[0];
        maxSoFar = prices[0];
        profit = 0;
        for(int i = 1;i < len;i++){
            if(prices[i]>maxSoFar)
                 maxSoFar = prices[i];
            else if(prices[i]>minSoFar && prices[i]< maxSoFar){}
            else{ 
                   if(maxSoFar-minSoFar > profit)
                       profit = maxSoFar-minSoFar;    
                   minSoFar = prices[i];
                   maxSoFar = prices[i];
            }     
        }
        if(maxSoFar - minSoFar > profit){
            profit = maxSoFar - minSoFar;
        }
        return profit;
    }
}
