/**
 * Definition for a binary tree node.
 * class TreeNode(var `val`: Int) {
 *     var left: TreeNode? = null
 *     var right: TreeNode? = null
 * }
 */

class Solution {
    fun kthSmallest(root: TreeNode?, k: Int): Int {
        val list = mutableListOf<Int>()

        fun traverse(node: TreeNode?) {
            if(node == null) return

            traverse(node.left)

            list.add(node.`val`)

            traverse(node.right)
        }

        traverse(root)
        return list[k-1]
    }
}
