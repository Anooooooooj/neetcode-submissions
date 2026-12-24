/**
 * Definition for singly-linked list.
 * class ListNode(var `val`: Int) {
 *     var next: ListNode? = null
 * }
 */

class Solution {
    fun reverseKGroup(head: ListNode?, k: Int): ListNode? {
        var slow: ListNode? = head
        var fast: ListNode? = head
        
        var tail: ListNode? = null
        var head: ListNode? = null
        
        while(slow != null) {
            var count = k
            while(count > 0 && fast != null) {
                fast = fast?.next
                count --
            }

            val reverse = (count == 0)
            var previous: ListNode? = null
            var localTail: ListNode? = null

            if(reverse) {
                while(slow != fast) {
                    val temp = slow?.next
                    slow?.next = previous

                    // prep for next iteration
                    previous = slow
                    if(localTail == null) {
                        localTail = previous
                    }
                    slow = temp
                }

                if(head == null) {
                    head = previous
                } else {
                    tail?.next = previous
                }
                tail = localTail
            
            } else {
                tail?.next = slow
                tail = tail?.next
                slow = slow?.next
                break
            }

        }
        return head
    }
}
