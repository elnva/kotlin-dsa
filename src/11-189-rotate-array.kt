class Solution {
    fun rotate(nums: IntArray, k: Int): Unit {
        var shift = nums.size - (k % nums.size)
        reverse(nums, 0, shift-1)
        reverse(nums, shift, nums.size - 1)
        reverse(nums, 0, nums.size - 1)

    }

    fun reverse(nums: IntArray, start:Int, end:Int): Unit {
        var left = start
        var right = end
        while(left<right){
            var temp = nums[left]
            nums[left] = nums[right]
            nums[right] = temp 
            left++
            right--
        }
    }
}