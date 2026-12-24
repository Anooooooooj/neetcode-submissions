/**
 * Definition for a binary tree node.
 * class TreeNode(var `val`: Int) {
 *     var left: TreeNode? = null
 *     var right: TreeNode? = null
 * }
 */

class Solution {
    fun lowestCommonAncestor(root: TreeNode?, p: TreeNode?, q: TreeNode?): TreeNode? {
        val setA = mutableSetOf<TreeNode>()
        val setB = mutableSetOf<TreeNode>()

        fun dfs(node: TreeNode?, find: TreeNode?, set: MutableSet<TreeNode>) {
            if(node == null) return
            if(find == null) return

            set.add(node)
            if(find.`val` > node.`val`) {
                dfs(node.right, find, set)
            } else if(node.`val` == find.`val`) {
                return 
            } else {
                dfs(node.left, find, set)
            }

        }

        dfs(root, p, setA)
        dfs(root, q, setB)

        return (setA intersect setB).lastOrNull()
    }
}
