/**
 * Definition for singly-linked list.
 * class ListNode(var `val`: Int) {
 *     var next: ListNode? = null
 * }
 */

class Solution {
    fun addTwoNumbers(l1: ListNode?, l2: ListNode?): ListNode? {
         var num1: Double = 0.0

        var iterator1 = l1
        var iterator2 = l2
        var head: ListNode? = null
        var headIt = head
        var carry = 0
        while(iterator1 != null || iterator2 != null || carry != 0) {
            val val1 = iterator1?.`val` ?: 0
            val val2 = iterator2?.`val` ?: 0
            val sum = val1 + val2 + carry

    

            var nodeVal = 0

            if(sum >= 10) {
                carry = 1
                nodeVal = sum % 10
            } else {
                carry = 0 
                nodeVal = sum
            }

            if(head == null) {
                head = ListNode(nodeVal)
                headIt = head
            } else {
                headIt?.next = ListNode(nodeVal)
                headIt = headIt?.next
            }

            iterator1 = iterator1?.next
            iterator2 = iterator2?.next
        }

        return head
    }
}
