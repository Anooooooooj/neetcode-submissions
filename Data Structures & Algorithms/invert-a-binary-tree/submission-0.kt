/**
 * Definition for a binary tree node.
 * class TreeNode(var `val`: Int) {
 *     var left: TreeNode? = null
 *     var right: TreeNode? = null
 * }
 */

class Solution {
    fun invertTree(root: TreeNode?): TreeNode? {
            
            fun traverse(node: TreeNode?) {
                if(node == null) return 
                
                val temp = node?.right
                node?.right = node?.left
                node?.left = temp

                traverse(node?.left)
                traverse(node?.right)
            }

            traverse(root)

            return root
    }
}
