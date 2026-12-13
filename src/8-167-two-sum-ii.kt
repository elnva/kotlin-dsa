class Solution {
    fun twoSum(numbers: IntArray, target: Int): IntArray {
        var left = 1
        var right = numbers.size
        while(left!=right){
            if(numbers[left-1]+numbers[right-1] == target) return intArrayOf(left,right)
            else if(numbers[left-1]+numbers[right-1] > target) right--
            else if(numbers[left-1]+numbers[right-1] < target) left++
        }
        return intArrayOf(left,right)
    }
}