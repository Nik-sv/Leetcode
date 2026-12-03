class Solution {
    public int maxProfit(int[] prices) {






    //    Algorithm 

    // 1. Assume every day is the buying day.
    // 2. For every buying day, check all future selling days.
    // 3. Calculate:-
    //       -> profit = sellprice - buyprice
    // 4. Store the maximum profit.
    // 5. Return the maximum profit.





















      int buyPrice = Integer.MAX_VALUE;
      int maxPro = 0;

      for(int i = 0; i < prices.length; i++) {
        if (buyPrice < prices[i]) {   // Profit
            int profit = prices[i] - buyPrice;   // todays Profit
            maxPro = Math.max(maxPro, profit);
            
        } else {
            buyPrice = prices[i];
        }
      }

     return maxPro;
    }
}