class Solution {
    public int left(TreeNode root){
        int count = 0;
        while(root != null){
            count++;
            root = root.left;
        }
        return count;
    }
    public int right(TreeNode root){
        int count = 0;
        while(root != null){
            count++;
            root = root.right;
        }
        return count;
    }
    public int countNodes(TreeNode root) {
        if(root==null){
            return 0;
        }
        int left = left(root);
        int right = right(root);
        if(left==right){
            return ((int)Math.pow(2, left)-1);
        }
        return countNodes(root.right) + countNodes(root.left) + 1;
    }
}