class Solution {
    HashMap<TreeNode, TreeNode> map = new HashMap<>();
    public void inorder(TreeNode root){
        if(root==null){
            return;
        }
        if(root.left != null){
            map.put(root.left, root);
            inorder(root.left);
        }
        if(root.right != null){
            map.put(root.right, root);
            inorder(root.right);
        }
    }
    public int ans(TreeNode root, TreeNode target){
        Queue<TreeNode> q = new LinkedList<>();
        HashSet<TreeNode> set = new HashSet<>();
        q.add(target);
        set.add(target);
        int count = -1;
        while(q.size()>0){
            int size = q.size();
            for(int i =0; i<size; i++){
                TreeNode val = q.remove();
                if(val.left != null && !set.contains(val.left)){
                    q.add(val.left);
                    set.add(val.left);
                }
                if(val.right != null && !set.contains(val.right)){
                    q.add(val.right);
                    set.add(val.right);
                }
                if(map.containsKey(val) && !set.contains(map.get(val))){
                    q.add(map.get(val));
                    set.add(map.get(val));
                }
            }
            count++;
        }
        return count;
    }
    public TreeNode search(TreeNode root, int start){
        if(root==null){
            return null;
        }
        if(root.val==start){
            return root;
        }
        TreeNode left = search(root.left, start);
        if(left != null){
            return left;
        }
        return search(root.right, start);
    }
    public int amountOfTime(TreeNode root, int start) {
        TreeNode a = search(root, start);
        inorder(root);
        return ans(root, a);
    }
}