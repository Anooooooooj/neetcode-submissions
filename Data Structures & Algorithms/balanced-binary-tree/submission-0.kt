/**
 * Definition for a binary tree node.
 * class TreeNode(var `val`: Int) {
 *     var left: TreeNode? = null
 *     var right: TreeNode? = null
 * }
 */

class Solution {
    fun isBalanced(root: TreeNode?): Boolean {
        var balanced = true

        fun traverse(node: TreeNode?): Int {
            if(node == null) return 0
            if(balanced == false) return 0

            val left = traverse(node?.left) + 1
            val right = traverse(node?.right) + 1 

            if(abs(right - left) > 1) balanced = false
            return maxOf(left, right)
        }

        traverse(root)
        return balanced
    }
}
