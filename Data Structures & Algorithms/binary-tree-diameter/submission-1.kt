/**
 * Definition for a binary tree node.
 * class TreeNode(var `val`: Int) {
 *     var left: TreeNode? = null
 *     var right: TreeNode? = null
 * }
 */

class Solution {
    fun diameterOfBinaryTree(root: TreeNode?): Int {
        var max = 0

        fun traverse(node: TreeNode?): Int {
            if(node == null) return 0

            
            val left = if(node.left != null) traverse(node?.left) + 1 else 0

            val right = if(node.right != null) traverse(node?.right) + 1 else 0

            max = maxOf(max, left + right)
            return maxOf(left, right)
        }

        traverse(root)

        return max
    }
}
