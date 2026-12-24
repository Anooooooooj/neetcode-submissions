/**
 * Definition for singly-linked list.
 * class ListNode(var `val`: Int) {
 *     var next: ListNode? = null
 * }
 */

class Solution {
    fun reverseList(head: ListNode?): ListNode? {
        var iterator: ListNode? = head
        var previous: ListNode? = null


        while (iterator != null) {
            val temp = iterator.next
            iterator.next = previous
            previous = iterator
            iterator = temp

        }

        return previous

    }
}
