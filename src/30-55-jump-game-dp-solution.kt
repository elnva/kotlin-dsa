class Solution {
    fun canJump(nums: IntArray): Boolean {
        val results = HashMap<Int,Boolean>()
        fun jumpCan(nums:IntArray, start:Int):Boolean{
            val cached = results[start]
            if (cached != null) return cached
            else if(start>nums.lastIndex) {
                results[start] = false
            }
            else if(start==nums.lastIndex){
                results[start] = true
            } else {
                var result = false
                for(i in 1..nums[start]){
                    result = result || jumpCan(nums, start+i)
                }
                results[start] = result
            }
            return results.getValue(start)
        }
        return jumpCan(nums, 0)
    }
}