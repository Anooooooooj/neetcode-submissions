/**
 * Definition for singly-linked list.
 * class ListNode(var `val`: Int) {
 *     var next: ListNode? = null
 * }
 */

class Solution {
    fun hasCycle(head: ListNode?): Boolean {
        var result = false

        val visited = 1000000
        var iterator = head

        while(iterator != null) {
            if(iterator.`val` == visited) {
                result = true
                break
            }

            iterator.`val` = visited
            iterator = iterator?.next
        }

        return result

    }
}
