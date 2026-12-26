class Solution {
    int value = -1;
    int count = 0;
    public void ans(TreeNode root, int k){
       if(root==null || count>k){
            return;
       }
       
      ans(root.left, k);
    count++;
    if(count==k){
        value = root.val;
        return;
    }
      ans(root.right, k);

    }
    public int kthSmallest(TreeNode root, int k) {
        value = -1;
        count = 0;
        ans(root, k);
        return value;

    }
}