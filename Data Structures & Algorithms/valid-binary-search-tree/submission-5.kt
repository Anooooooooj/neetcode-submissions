/**
 * Definition for a binary tree node.
 * class TreeNode(var `val`: Int) {
 *     var left: TreeNode? = null
 *     var right: TreeNode? = null
 * }
 */

class Solution {
   
    fun isValidBST(root: TreeNode?): Boolean {
    

        var res = true

        if(root  == null) return true

        fun traverse(node: TreeNode?, min: Long, max: Long) {
            if(node == null) return
            
            if(node.`val`.toLong() !in (min+1L)..<max) {
                res = false
                return 
            }
            traverse(node.left, min, node.`val`.toLong())
            traverse(node.right, node.`val`.toLong(), max) 
        }

        traverse(root, Long.MIN_VALUE, Long.MAX_VALUE)
        
        return res
    }
}
