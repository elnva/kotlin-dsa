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
import kotlin.math.min
class Solution {
    fun isValidBST(root: TreeNode?): Boolean {
        fun dfs(root: TreeNode?, minLimit: Long, maxLimit: Long): Boolean{
            if(root == null) return true
            if(root.`val` <= minLimit || root.`val` >= maxLimit) return false
            var leftResult = dfs(root.left, minLimit, root.`val`.toLong())
            var rightResult = dfs(root.right, root.`val`.toLong(), maxLimit)
            return leftResult && rightResult
        }

        return dfs(root, Long.MIN_VALUE, Long.MAX_VALUE)
    }
}