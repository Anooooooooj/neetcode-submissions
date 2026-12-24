/**
 * Definition for a binary tree node.
 * class TreeNode(var `val`: Int) {
 *     var left: TreeNode? = null
 *     var right: TreeNode? = null
 * }
 */

class Solution {
    fun levelOrder(root: TreeNode?): List<List<Int>> {
        val res = mutableListOf<List<Int>>()

        fun bfs(list: List<TreeNode?>) {
            if(list.isEmpty()) return
            val resList = list.mapNotNull{ it?.`val`}

            if(!resList.isEmpty())
                res.add(resList)

            val newList = mutableListOf<TreeNode?>()
            for(node in list) {
                if(node != null) {
                    newList.add(node.left)
                    newList.add(node.right)   
                }
                 
            }
            bfs(newList) 
        }

        bfs(listOf(root))

        return res 
    }
}
