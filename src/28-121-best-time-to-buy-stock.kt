import kotlin.math.max
class Solution {
    fun maxProfit(prices: IntArray): Int {
        var minSoFar = Int.MAX_VALUE
        var largestDifference = 0

        for(price in prices){
            if(price<minSoFar) minSoFar = price
            largestDifference = max(largestDifference, price-minSoFar)
        }
        return largestDifference
    }
}