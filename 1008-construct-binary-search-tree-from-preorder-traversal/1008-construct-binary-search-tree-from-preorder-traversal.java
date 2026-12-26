class Solution {
    int i;
    public TreeNode ans(int p[], long max){
        if(i==p.length || p[i]>max){
            return null;
        }
        TreeNode a = new TreeNode(p[i++]);
        a.left = ans(p, a.val);
        a.right = ans(p, max);
        return a;
    }
    public TreeNode bstFromPreorder(int[] p) {
        i = 0;
        return ans(p, Long.MAX_VALUE);
    }
}