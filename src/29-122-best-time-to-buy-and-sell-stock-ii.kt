class Solution {
    fun maxProfit(prices: IntArray): Int {
        var total = 0
        for(i in 1 until prices.size){
            if(prices[i]>prices[i-1]) total += prices[i]-prices[i-1]
        }
        return total
    }
}