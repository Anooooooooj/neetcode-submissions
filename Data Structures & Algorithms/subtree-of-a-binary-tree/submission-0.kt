/**
 * Definition for a binary tree node.
 * class TreeNode(var `val`: Int) {
 *     var left: TreeNode? = null
 *     var right: TreeNode? = null
 * }
 */
import java.util.Collections
class Solution {
    fun isSubtree(root: TreeNode?, subRoot: TreeNode?): Boolean {
 
        var found = false
        var list1 = mutableListOf<Int>()
        var list2 = mutableListOf<Int>()

        fun preorder(node: TreeNode?, list: MutableList<Int>) {
            

            list.add(node?.`val` ?: -1000000)
            if(node == null) return
            preorder(node.left, list)
            preorder(node.right, list)    
            
        }


        preorder(subRoot, list1)
        preorder(root, list2)



        return Collections.indexOfSubList(list2, list1) != -1

        
    }
}
