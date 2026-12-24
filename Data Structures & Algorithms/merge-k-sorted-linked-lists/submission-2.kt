/**
 * Definition for singly-linked list.
 * class ListNode(var `val`: Int) {
 *     var next: ListNode? = null
 * }
 */

class Solution {
    fun mergeKLists(lists: Array<ListNode?>): ListNode? {
        var result: ListNode? = null
        var iterator = result

        val priQueue = PriorityQueue<ListNode>(
             compareBy<ListNode> { it.`val` }
        )

        for(node in lists) {
            if(node!= null)
                priQueue.add(node)
        }

        while(!priQueue.isEmpty()) {
            val min = priQueue.poll()
        
            if(result == null) {
                result = min
                iterator = result
            } else {
                iterator?.next = min
                iterator = iterator?.next
            }
            
            min?.next?.let { priQueue.add(it) }


        }

        return result  
    }
}
