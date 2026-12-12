class Solution {
    fun containsDuplicate(nums: IntArray): Boolean {
        val map = HashMap<Int, Boolean>()
        for(num in nums){
            if(map.containsKey(num)) return true;
            map[num] = true
        }
        return false
    }
}

fun main(){
    println(Solution().containsDuplicate(intArrayOf(3, 1, 2, 1)))
}