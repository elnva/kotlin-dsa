class Solution {
    fun canJump(nums: IntArray): Boolean {
        var farthest = 0;
        for(i in nums.indices){
            if (i > farthest) return false
            val reachable = i + nums[i]
            if(reachable>farthest) farthest = reachable
        }
        return true
    }
}