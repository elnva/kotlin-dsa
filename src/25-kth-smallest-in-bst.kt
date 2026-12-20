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
    fun kthSmallest(root: TreeNode?, k: Int): Int {
        var elements = mutableListOf<Int>()
        fun dfs(root: TreeNode?){
            if(root==null || elements.size == k) return
            dfs(root.left)
            elements.add(root.`val`)
            if (elements.size == k) return // chatgpt bunu da ekletti sag tarafa da girmiyoruz
            dfs(root.right)
        }
        dfs(root)
        return elements[k-1]
    }
}