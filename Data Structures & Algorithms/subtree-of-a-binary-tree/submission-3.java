/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

class Solution {  
    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
return dfs(root,subRoot,subRoot);
    }

    boolean dfs(TreeNode root, TreeNode subRoot,TreeNode actualRoot){

if(root==null) return subRoot==null;
if(root!=null&& subRoot==null)
    return dfs(root,actualRoot,actualRoot);


if(root.val==subRoot.val && dfs(root.left,subRoot.left,actualRoot)&&dfs(root.right,subRoot.right,actualRoot)){
    return true;

}else{
    ;
    return dfs(root.left,actualRoot,actualRoot)||dfs(root.right,actualRoot,actualRoot);
}

    }
}
