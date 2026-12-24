/**
 * Definition for a binary tree node.
 * class TreeNode(var `val`: Int) {
 *     var left: TreeNode? = null
 *     var right: TreeNode? = null
 * }
 */

class Solution {
    fun maxDepth(root: TreeNode?): Int {
        
        fun traverse(node: TreeNode?): Int {
            if (node == null) return 0

            return maxOf(traverse(node?.left) + 1, traverse(node?.right) + 1)
        }

        return traverse(root)
    }
}
