class Solution {
    int idx = 0;
    public TreeNode ans(int[]p, int []in, int start, int end){
        if(start>end){
            return null;
        }
        int rootp = p[idx];
        int pos = -1;
        for(int i = start; i<=end; i++){
            if(rootp==in[i]){
                pos = i;
                break;
            }
        }
        idx++;
        TreeNode root = new TreeNode(rootp);
        root.left = ans(p, in, start, pos-1);
        root.right = ans(p, in, pos+1, end);
        return root;
    }
    public TreeNode buildTree(int[] p, int[] in) {
        idx = 0;
        int n = p.length;
        return ans(p, in, 0, n-1);
    }
}