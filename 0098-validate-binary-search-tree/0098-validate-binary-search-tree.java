class Solution {
    public boolean ans(TreeNode root, long max, long min){
        if(root==null){
            return true;
        }
        if(root.val<=min || root.val>=max){
            return false;
        }
        boolean left = ans(root.left, root.val, min);
        boolean right = ans(root.right, max, root.val);
        return left && right;

    }
    public boolean isValidBST(TreeNode root) {
        return ans(root, Long.MAX_VALUE, Long.MIN_VALUE);
    }
}