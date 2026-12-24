class Solution {
    int idx;
    public TreeNode ans(int in[], int p[], int start, int last){
        if(start>last){
            return  null;
        }
        int val = p[idx];
        int pos = -1;
        for(int i = start; i<=last; i++){
            if(in[i]==val){
                pos = i;
            }
        }
        idx--;
        TreeNode root = new TreeNode(val);
        root.right = ans(in, p, pos+1, last);
        root.left = ans(in, p, start, pos-1);
        
        return root;
    }
    public TreeNode buildTree(int[] in, int[] p) {
        int n = p.length-1;
        idx = n;
        return ans(in, p, 0, n);
    }
}