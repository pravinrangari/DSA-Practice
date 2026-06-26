//Best time to buy and sell stock 
//You are given an array prices where prices[i] is the price of a given stock on the ith day.
//You want to maximize your profit by choosing a single day to buy one stock and choosing a different day in the future to sell that stock.
//Return the maximum profit you can achieve from this transaction. 
//If you cannot achieve any profit, return 0 
//Example 1: Input: prices = [7,1,5,3,6,4] Output: 5 Explanation: Buy on day 2 (price = 1) 
//and sell on day 5 (price = 6), profit = 6-1 = 5.	
//Note that buying on day 2 and selling on day 1 is not allowed because you must buy befor

package ArrayProgram;
public class Besttimetobuyandsellstock {
	    static int maxProfit(int[] prices) {
	        int n = prices.length;
	        int res = 0;
	        // check every buy day
	        for (int i = 0; i < n - 1; i++) {
	            // check every sell day after buy day
	            for (int j = i + 1; j < n; j++) {
	                int profit = prices[j] - prices[i];
	                if (profit > res) {
	                    res = profit;
	                }
	            }
	        }
	        return res;
	    }
	    public static void main(String[] args) {
	        int[] prices = {7, 1, 5, 3, 6, 4};
	        System.out.println(maxProfit(prices));
	    }
	}
	
	

