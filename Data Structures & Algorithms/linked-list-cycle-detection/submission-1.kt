/**
 * Definition for singly-linked list.
 * class ListNode(var `val`: Int) {
 *     var next: ListNode? = null
 * }
 */

class Solution {
    fun hasCycle(head: ListNode?): Boolean {
        var result = false

        var slow = head
        var fast = head?.next

        while(fast != null) {
            if(fast == slow) {
                result = true
                break
            }

            fast = fast?.next?.next
            slow = slow?.next
        }

        return result

    }
}
