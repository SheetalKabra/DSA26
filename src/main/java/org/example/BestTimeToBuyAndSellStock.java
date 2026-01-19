package org.example;

public class BestTimeToBuyAndSellStock {
    public static void main(String[] args) {
        System.out.println(maxProfit(new int[]{7,1,5,3,6,4}));
        System.out.println(maxProfit(new int[]{7,6,4,3,1}));
    }

    public static int maxProfit(int[] prices) {
        int profit = 0;
        int buyingRate = prices[0];
        for(int i=1; i<prices.length; i++){
            if(prices[i] < buyingRate){
                buyingRate = prices[i];
            }else{
                profit = Math.max((prices[i] - buyingRate), profit);
            }
        }
        return profit;
    }
}
