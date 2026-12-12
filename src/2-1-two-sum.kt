class Solution {
    fun twoSum(nums: IntArray, target: Int): IntArray {
        val map = HashMap<Int, Int>()
        for((index, num) in nums.withIndex()){
            val rest = target - num
            if(map.containsKey(rest)){
                return intArrayOf(index, map.getValue(rest))
            }
            map[num] = index
        }
        return intArrayOf()
    }
}

fun main(){
    println(Solution().twoSum(intArrayOf(3, 1, 2, 1), 2).contentToString())
}