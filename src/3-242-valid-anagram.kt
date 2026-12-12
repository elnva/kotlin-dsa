class Solution {
    fun isAnagram(s: String, t: String): Boolean {
        // return s.toCharArray().sorted().joinToString("") == t.toCharArray().sorted().joinToString("")

        // if (s.length != t.length) return false
        // return s.groupingBy { it }.eachCount() == t.groupingBy { it }.eachCount()
        if (s.length != t.length) return false // Ottimizzazione immediata

        val map = HashMap<Char, Int>()
        for (char in s){
            map[char] = (map[char] ?: 0) + 1
        }
        for (char in t){
            map[char] = (map[char] ?: 0) - 1
        }
        return map.values.toTypedArray().all { it == 0 }
    }
}