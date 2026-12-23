class Pair{
    TreeNode root;
    int val;
    public Pair(TreeNode root, int val){
        this.root = root;
        this.val = val;
    }
}
class Solution {
    public int widthOfBinaryTree(TreeNode root) {
        Queue<Pair> q = new LinkedList<>();
        q.add(new Pair(root, 0));
        int max = 0;
        while(q.size()>0){
            int size = q.size();
            Pair t = q.peek();
            int start = t.val;
            int last = 0;
            for(int i =0; i<size; i++){
                Pair p = q.remove();
                TreeNode node = p.root;
                int val = p.val;
                if(i==size-1){
                    last = val;
                }
                if(node.left != null){
                    q.add(new Pair(node.left, 2*val+1));
                }
                if(node.right != null){
                    q.add(new Pair(node.right, 2*val + 2));
                }
            }
            max = Math.max(max, last-start+1);
        }
        return max;
    }
}