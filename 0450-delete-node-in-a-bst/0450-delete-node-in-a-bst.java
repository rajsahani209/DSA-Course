class Solution {
    public TreeNode deleteNode(TreeNode root, int key) {
        if(root==null){
            return root;
        }
        if(root.val<key){
            root.right = deleteNode(root.right, key);
        }
        else if(root.val>key){
            root.left = deleteNode(root.left, key);
        }
        else{
            if(root.right==null && root.left==null){
                return null;
            }
            else if(root.right==null){
                return root.left;
            }
            else if(root.left==null){
                return root.right;
            }
            else{
                TreeNode a = def(root.left);
                root.val = a.val;
                root.left = deleteNode(root.left, a.val);
            }
        }
        return root;
    }
     public TreeNode def(TreeNode root){
            while(root.right != null){
                root = root.right;
            }
            return root;
        }
}