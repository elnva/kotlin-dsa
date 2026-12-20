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
class Solution {
    fun rightSideView(root: TreeNode?): List<Int> {
        if(root==null) return emptyList()
        val output = mutableListOf<Int>()
        val queue = ArrayDeque<TreeNode>()
        queue.addLast(root)
        while (queue.isNotEmpty()) {
                val levelSize = queue.size
                repeat(levelSize) { i ->
                    //
                    if(i == levelSize - 1) output.add(queue.first().`val`)
                    val node = queue.removeFirst()
                    val left = node.left
                    if (left != null) queue.addLast(left)
                    val right = node.right
                    if (right != null) queue.addLast(right)
                }
        }
        return output
    }
}