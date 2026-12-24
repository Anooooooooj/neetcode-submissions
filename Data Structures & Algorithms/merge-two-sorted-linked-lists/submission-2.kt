/**
 * Definition for singly-linked list.
 * class ListNode(var `val`: Int) {
 *     var next: ListNode? = null
 * }
 */

class Solution {
    fun mergeTwoLists(list1: ListNode?, list2: ListNode?): ListNode? {
        var head: ListNode? = null
        var presious: ListNode? = null

        var iterator1: ListNode? = list1
        var iterator2: ListNode? = list2

    
        while (iterator1 != null || iterator2 != null) {
            
            val nodeToAdd = NodeToAdd()

            when {
                iterator1?.`val` == null -> {
                    nodeToAdd.iterator2 = iterator2
                }
                iterator2?.`val` == null -> {
                    nodeToAdd.iterator1 = iterator1
                }
                iterator1?.`val` ?: 1000 < iterator2?.`val` ?: 1000 -> {
                    nodeToAdd.iterator1 = iterator1
                }
                iterator2?.`val` ?: 1000 < iterator1?.`val` ?: 1000 -> {
                    nodeToAdd.iterator2 = iterator2
                }
                else -> {
                    nodeToAdd.iterator2 = iterator2
                    nodeToAdd.iterator1 = iterator1
                }
            }


            if(nodeToAdd.iterator1 != null) {
                if(presious == null) {
                    head = iterator1
                    presious = iterator1
                } else {
                    presious?.next = iterator1
                    presious = iterator1
                }
                iterator1 = iterator1?.next 
            }

            if(nodeToAdd.iterator2 != null) {
                if(presious == null) {
                    head = iterator2
                    presious = iterator2
                } else {
                    presious?.next = iterator2
                    presious = iterator2
                }
                iterator2 = iterator2?.next
            }

        }

        return head
        
    }

    data class NodeToAdd (
        var iterator1: ListNode? = null,
        var iterator2: ListNode? = null
    )
        
}
