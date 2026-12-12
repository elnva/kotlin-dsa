class Solution {
    fun groupAnagrams(strs: Array<String>): List<List<String>> {
        // 1. Explicitly specify types to avoid "Type inference failed"
        val map = mutableMapOf<String, MutableList<String>>()
        for (str in strs) {
            // 2. Create the grouping key (e.g., sort characters: "eat" -> "aet")
            val key = str.toCharArray().sorted().joinToString("")
        
            // 3. Get the list for 'key' (or create a new one) and add the original 'str'
            map.getOrPut(key) { mutableListOf() }.add(str)
        }
        // 4. Return all grouped lists directly as List<List<String>>
        return map.values.toList()
    }
}