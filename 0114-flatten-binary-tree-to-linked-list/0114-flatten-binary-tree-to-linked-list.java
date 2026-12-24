class Solution {
    TreeNode next;
    public void flatten(TreeNode root) {
        if(root==null){
            return;
        }
        flatten(root.right);
        flatten(root.left);
       root.right = next;
       root.left = null;
       next = root;
    }
}