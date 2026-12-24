class Solution {
    fun maxProfit(prices: IntArray): Int {
        var b = 0
        var s = 1
        
        var maxProfit = 0

        if(prices.size == 1) {
            return 0
        }

        while (s < prices.size) {

            if(prices[b] < prices[s]) {
                maxProfit = maxOf(prices[s] - prices[b], maxProfit) 
            } else {
                b = s
            }

            s += 1
        }

        return maxProfit 
    }
}
