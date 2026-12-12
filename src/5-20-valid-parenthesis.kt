class Solution {
    fun isValid(s: String): Boolean {
        if(s.length % 2 != 0) return false
        val stack = ArrayDeque<Char>()
        s.toCharArray().forEach{
            if (it=='(' || it=='[' || it=='{') stack.addLast(it)
            else {
                val peek = stack.lastOrNull();
                if(peek==null) return false
                if(it==')' && peek=='(') stack.removeLastOrNull()
                if(it==')' && peek!='(') return false
                if(it==']' && peek=='[') stack.removeLastOrNull()
                if(it==']' && peek!='[') return false
                if(it=='}' && peek=='{') stack.removeLastOrNull()
                if(it=='}' && peek!='{') return false
            }
        }
        return stack.size == 0
    }
}

// class Solution {
//     fun isValid(s: String): Boolean {
//         if (s.length % 2 != 0) return false
        
//         val stack = ArrayDeque<Char>()
        
//         for (char in s) {
//             when (char) {
//                 '(' -> stack.addLast(')')
//                 '[' -> stack.addLast(']')
//                 '{' -> stack.addLast('}')
//                 else -> {
//                     if (stack.isEmpty() || stack.removeLast() != char) {
//                         return false
//                     }
//                 }
//             }
//         }
        
//         return stack.isEmpty()
//     }
// }
// Usa il codice con cautela.

// Why this is easier:

// • Push expected matches: When you see an opening bracket like '(', push ')' onto the stack. Later, you only need to check if the current character equals stack.removeLast().
// • Iterate directly over String: You don't need .toCharArray()—Kotlin lets you loop over a String directly with for (char in s), which avoids allocating extra memory.
// • Eliminate repetitive if checks: A single when block handles all cases cleanly, and stack.removeLastOrNull() != char handles both empty-stack checks and mismatch checks in one line (even shorter than the isEmpty() check above!).

