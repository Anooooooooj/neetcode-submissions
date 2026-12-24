/**
 * Definition for a binary tree node.
 * class TreeNode(var `val`: Int) {
 *     var left: TreeNode? = null
 *     var right: TreeNode? = null
 * }
 */

class Solution {
    fun isSameTree(p: TreeNode?, q: TreeNode?): Boolean {
            var same = true

            fun traverse(node1: TreeNode?, node2: TreeNode?) {
                if(node1 == null && node2 == null) return

                if(same == false) return

                if(node1?.`val` != node2?.`val`) same = false

                traverse(node1?.left, node2?.left)
                traverse(node1?.right, node2?.right)

            }

            traverse(p, q)
            return same 
    }
}
