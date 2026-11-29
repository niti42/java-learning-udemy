package section2_arrays_l1.max_stock_profit;

public class MaxProfit {
    public static int maxProfit(int[] prices) {
        int max_profit = 0;
        for(int p=0; p<prices.length -1; p++){
            int curr_price = prices[p];
            for(int q=p+1; q<prices.length; q++){
                int profit = prices[q]-curr_price;
                if(profit > max_profit){
                    max_profit = profit;
                }
            }
            }
        return max_profit;
        }
    public static int maxProfit2(int[] prices) {
        if(prices==null || prices.length==0){
            return 0;
        }
        int max_profit = 0;
        int lowest_price = prices[0];
        for(int p=1; p<prices.length; p++){
            if(prices[p]<lowest_price){
                lowest_price = prices[p];
            }
            int profit = prices[p]-lowest_price;
            if(profit > max_profit){
                max_profit = profit;
            }
        }
        return max_profit;
    }

    }

