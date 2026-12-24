/**
 * Definition for a binary tree node.
 * class TreeNode(var `val`: Int) {
 *     var left: TreeNode? = null
 *     var right: TreeNode? = null
 * }
 */

class Solution {
    fun maxPathSum(root: TreeNode?): Int {
        var max = -100000
        var res = Int.MIN_VALUE
        
        fun traverse(node: TreeNode?): Int {
            if (node == null) return 0

            val leftMax = maxOf(traverse(node.left), 0)
            val rightMax = maxOf(traverse(node.right), 0)

            res = maxOf(res, node.`val` + leftMax + rightMax)
                
            return node.`val` + maxOf(leftMax, rightMax)

        }

        traverse(root)

        return res
    }
}
