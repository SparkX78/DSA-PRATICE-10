public class LowestCommonAncestor {
    static class TreeNode{
        TreeNode left;
        TreeNode right;
        int data;
        TreeNode(int data){
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }
    public static TreeNode LCA(TreeNode root, TreeNode p, TreeNode q){
        if(root == null ){
            return null;
        }
        if(root == p || root == q){
            return root;
        }
        TreeNode leftN = LCA(root.left, p, q);
        TreeNode rightN = LCA(root.right, p, q);

        if(leftN != null && rightN != null){
            return root;
        }
        if(leftN != null){
            return leftN;
        }
        return rightN;
        
    }
    public static void main(String[] args){
        TreeNode root = new TreeNode(3);
        root.left = new TreeNode(5);
        root.left.right = new TreeNode(2);
        TreeNode p = new TreeNode(7);
        TreeNode q = new TreeNode(4);
        root.left.right.left = p;
        root.left.right.right = q;
        root.left.left = new TreeNode(6);
        root.right = new TreeNode(1);
        root.right.left = new TreeNode(0);
        root.right.right = new TreeNode(8);

        TreeNode result = LCA(root, p, q);
        if(result != null){
            System.out.println(result.data);
        }
        else{
            System.out.println("null");
        }
        
    }
}
