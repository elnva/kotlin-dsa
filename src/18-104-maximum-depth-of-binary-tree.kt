/**
 * Example:
 * var ti = TreeNode(5)
 * var v = ti.`val`
 * Definition for a binary tree node.
 * class TreeNode(var `val`: Int) {
 *     var left: TreeNode? = null
 *     var right: TreeNode? = null
 * }
 */
import kotlin.math.max
class Solution {
    fun maxDepth(root: TreeNode?): Int {
        if(root == null) return 0
        if(root.left==null && root.right == null) { // leaf node
            return 1
        }
        return max(maxDepth(root.left)+1, maxDepth(root.right)+1)
    }
}