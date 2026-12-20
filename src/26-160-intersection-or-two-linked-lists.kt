/**
 * Example:
 * var li = ListNode(5)
 * var v = li.`val`
 * Definition for singly-linked list.
 * class ListNode(var `val`: Int) {
 *     var next: ListNode? = null
 * }
 */

class Solution {
    fun getIntersectionNode(headA:ListNode?, headB:ListNode?):ListNode? {
        var ptr_a = headA
        var ptr_b = headB

        while(ptr_a!=ptr_b){
            ptr_a = if (ptr_a == null) headB else ptr_a.next
            ptr_b = if (ptr_b == null) headA else ptr_b.next
        }

        return ptr_a
    }
}