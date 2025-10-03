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
    public boolean isSameTree(TreeNode p, TreeNode q) {
        boolean isPNull = p == null;
        boolean isQNull = q == null;
        if(isPNull & isQNull) {
            return true;
        } else if (isPNull ^ isQNull){
            return false;
        } else {
          boolean status = p.val == q.val;
          status &= isSameTree(p.left, q.left);
          status &= isSameTree(p.right, q.right);
          return status;
        }
    }
}
