class Solution {
    public TreeNode ans(TreeNode root, TreeNode p, TreeNode q){
        if(root==null){
            return root;
        }
        if(root==p || root==q){
            return root;
        }
        TreeNode left = ans(root.left, p, q);
        TreeNode right = ans(root.right, p, q);
        if(left != null && right != null){
            return root;
        }
        else if(left==null){
            return right;
        }
        else{
            return left;
        }
    }
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        return ans(root, p, q);
    }
}