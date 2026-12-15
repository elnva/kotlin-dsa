class NumArray(nums: IntArray) {
    private var sumMap = nums.runningReduce { acc, n -> acc + n }

    fun sumRange(left: Int, right: Int): Int {
        if(left == 0) return sumMap[right]
        return sumMap[right]-sumMap[left-1]
    }
}

/**
 * Your NumArray object will be instantiated and called as such:
 * var obj = NumArray(nums)
 * var param_1 = obj.sumRange(left,right)
 */