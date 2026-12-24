/**
 * Definition for a binary tree node.
 * class TreeNode(var `val`: Int) {
 *     var left: TreeNode? = null
 *     var right: TreeNode? = null
 * }
 */

class Solution {
    fun rightSideView(root: TreeNode?): List<Int> {
        val res = mutableListOf<Int>()

        fun traverse(list: List<TreeNode>) {
            if(list.isEmpty()) return 

            res.add(list.last().`val`)

            val newList = mutableListOf<TreeNode>()

            for(node in list) {
                node.left?.let { newList.add(it)}
                node.right?.let { newList.add(it)}
            }

            traverse(newList)
        }

        if(root == null) return emptyList<Int>()
        
        traverse(listOf(root))

        return res
    }
}
