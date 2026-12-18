class Solution {
    fun search(nums: IntArray, target: Int): Int {
        var start = 0
        var end = nums.size - 1
        while (start <= end) {
            val mid = start + (end - start) / 2 // binary search kurali
            // [2,4,5,6,7,0,1]
            // [4,5,6,7,0,1,2,3]
            if (nums[mid] == target) return mid
            // sol sirali
            if (nums[mid] > nums[end]) {
                if (nums[start] <= target && target < nums[mid]) {
                    end = mid - 1
                } else {
                    start = mid + 1
                }
            } else {
                // sag sirali
                if (nums[mid] < target && target <= nums[end]) {
                    start = mid + 1
                } else {
                    end = mid - 1
                }
            }


        }
        return -1
    }
}