/*
Definition for a Node.
class Node(var `val`: Int) {
    var neighbors: ArrayList<Node?> = ArrayList()
}
*/

class Solution {
    fun cloneGraph(node: Node?): Node? {
        
        val map = mutableMapOf<Node, Node>()
        var result: Node? = null

        if(node == null) return null

        if(node.neighbors.isEmpty()) return Node(
            node.`val`
        )

        fun dfs(iterator: Node?, preNode: Node?) {

            if(iterator == null) return

            val newNode = map[iterator] ?: run {
                val node = Node(
                    iterator.`val`,
                )
                map[iterator] = node
                node 
            }

            if(newNode.neighbors.size == iterator.neighbors.size) return

            if(preNode != null) {
                newNode.neighbors.add(preNode)
            } else {
                result = newNode
            }


            for(node in iterator.neighbors) {
                if(map[node] != null) {
                    map[node]!!.neighbors.add(newNode)
                } else {
                    dfs(node, newNode)
                }
                
            }

        }

        dfs(node, null)

        return result 
    }
}
