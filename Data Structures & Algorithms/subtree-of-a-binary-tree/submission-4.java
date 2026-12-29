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
return dfs(root,subRoot);
    }

    boolean dfs(TreeNode root, TreeNode subRoot){



if(isPotentialSubtree(root,subRoot) && isSubTree(root,subRoot)) return true;
else if(root==null) return false;
    else return dfs(root.left,subRoot)||dfs(root.right,subRoot);


    }

    boolean isPotentialSubtree(TreeNode root,TreeNode subRoot){
        
        if((root==null&& subRoot!=null ) || (root!=null && subRoot==null)) return false;
         return (root==null && subRoot==null||root.val==subRoot.val) ;
         
    }

     boolean isSubTree(TreeNode root,TreeNode subRoot){
        if (root==null && subRoot==null) return true;
        if((root==null&& subRoot!=null ) || (root!=null && subRoot==null)) return false;
        
boolean a=(root.val==subRoot.val);
boolean b=isSubTree(root.left,subRoot.left);
boolean c=isSubTree(root.right , subRoot.right);
        return a && b && c;

        
    }
}
