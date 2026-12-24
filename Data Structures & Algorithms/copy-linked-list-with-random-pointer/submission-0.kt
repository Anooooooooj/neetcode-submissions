/*
// Definition for a Node.
class Node(var `val`: Int) {
    var next: Node? = null
    var random: Node? = null
}
*/

class Solution {
    fun copyRandomList(head: Node?): Node? {
        
        var map = mutableMapOf<Node?, Node?>()


        var iterator = head

        while(iterator != null) {
            map[iterator] = Node(iterator.`val`)
            iterator = iterator?.next
        }

        iterator = head

        while(iterator != null) {
            val node = map[iterator]
            node?.next = map[iterator.next]
            node?.random = map[iterator.random]
            iterator = iterator?.next
        }

        return map[head]

    }
}
