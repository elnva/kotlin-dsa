class Solution {
    fun isPalindrome(s: String): Boolean {
        if(s.length < 2) return true
        val filtered = (s.filter { it.isLetterOrDigit() }).trim().lowercase()
        var left = 0
        var right = filtered.length - 1;
        while(left<right){
            if(filtered[left]==filtered[right]){
                left++
                right--
            } else {
                return false
            }
        }
        return true
    }
}