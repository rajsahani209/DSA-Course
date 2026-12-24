
public class Codec {
    public String serialize(TreeNode root) {
        if(root==null){
            return "";
        }
        Queue<TreeNode> q = new LinkedList<>();
        StringBuilder sb = new StringBuilder();
        q.add(root);
        while(q.size()>0){
            TreeNode a = q.remove();
            if(a==null){
                sb.append("null,");
            }
            else{
                sb.append(a.val +",");
                q.add(a.left);
                q.add(a.right);
            }
        }
        sb.deleteCharAt(sb.length()-1);
        return sb.toString();
    }

    public TreeNode deserialize(String data) {
        if(data==null || data.length()==0){
            return null;
        }
        String a[] = data.split(",");
        TreeNode root = new TreeNode(Integer.parseInt(a[0]));
        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);
        int i = 1;
        while(q.size()>0 && i<a.length){
            TreeNode b = q.remove();
            if(i<a.length && !a[i].equals("null")){
                b.left = new TreeNode(Integer.parseInt(a[i]));
                q.add(b.left);
            }
            i++;
            if(i<a.length && !a[i].equals("null")){
                b.right = new TreeNode(Integer.parseInt(a[i]));
                q.add(b.right);
            }
            i++;
        }
        return root;
    }
}
