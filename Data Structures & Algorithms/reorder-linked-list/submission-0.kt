/**
 * Definition for singly-linked list.
 * class ListNode(var `val`: Int) {
 *     var next: ListNode? = null
 * }
 */

class Solution {
    fun reorderList(head: ListNode?): Unit {
         var slow = head
        var fast = head

        if(fast == null) return 

        while(fast?.next != null) {
            slow = slow?.next
            fast = fast?.next?.next
        }

        var iterator = slow
        var prev: ListNode? = null

        while(iterator != null) {
            val temp = iterator?.next
            iterator?.next = prev
            prev = iterator
            iterator = temp
        }

        iterator = head

        while(iterator != slow && prev != slow) {
            val temp = iterator?.next

            iterator?.next = prev
            prev = prev?.next
            iterator?.next?.next = temp

        
            iterator = temp
        }


    }
}
