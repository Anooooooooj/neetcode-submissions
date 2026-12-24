/**
 * Definition for a binary tree node.
 * class TreeNode(var `val`: Int) {
 *     var left: TreeNode? = null
 *     var right: TreeNode? = null
 * }
 */

class Solution {
    fun goodNodes(root: TreeNode?): Int {
    

        var res = 0

        fun traverse(node: TreeNode?, max: Int) {
            if(node == null) return

            if(res == 0) {
                res += 1
            } else if(node.`val` >= max) {
                res += 1
            }

            val newMax = maxOf(node.`val`, max)

            traverse(node.left, newMax)
            traverse(node.right, newMax)
        }


        traverse(root, -10000)

        return res
    }


}
