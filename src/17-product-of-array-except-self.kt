
class Solution {
    fun productExceptSelf(nums: IntArray): IntArray {
        // val leftProduct = IntArray(nums.size)
        // leftProduct[0] = 1
        // for (i in 1 .. nums.lastIndex) {
        //     leftProduct[i] = leftProduct[i-1] * nums [i-1]
        // }
        // val rightProduct = IntArray(nums.size)
        // rightProduct[nums.size-1] = 1
        // for(i in rightProduct.lastIndex - 1 downTo 0){
        //     rightProduct[i] = rightProduct[i + 1] * nums[i + 1]
        // }
        // val result = IntArray(nums.size)
        // for(i in 0..nums.lastIndex){
        //     result[i] = rightProduct[i] * leftProduct[i] 
        // }
        // return result
         val result = IntArray(nums.size)
        result[0] = 1
        for (i in 1 .. nums.lastIndex) {
            result[i] = result[i-1] * nums [i-1]
        }
        var right = 1
        // 1,1,2,6
        // 1,2,3,4
        // 
        for (i in nums.lastIndex - 1 downTo 0) {
            right *= nums[i+1]
            result[i] *= right
        }
        return result
    }
}