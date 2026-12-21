import kotlin.math.max
class Solution {
    fun hIndex(citations: IntArray): Int {
        citations.sort()
        citations.reverse()
        var largestIndex = -1
        for(i in citations.indices){
            if(citations[i]>i) largestIndex = max(largestIndex, i)
        }
        return largestIndex + 1
    }
}