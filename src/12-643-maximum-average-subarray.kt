class Solution {
    fun findMaxAverage(nums: IntArray, k: Int): Double {
        if(nums.size == 1) return nums[0].toDouble()
        var sum = 0.0;
        var bestSum = Double.NEGATIVE_INFINITY;
        for(i in 0 until nums.size){
            sum += nums[i]
            if(i>=k){
                sum -= nums[i-k]
            }
            // Pencere tamamen dolduysa
            // en iyi toplamı güncelle.
            if (i >= k - 1 && sum > bestSum) {
                bestSum = sum
            }
        }

        return (bestSum / k)
    }
}