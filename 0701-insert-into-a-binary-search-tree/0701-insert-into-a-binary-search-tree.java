class Solution {
    private TreeNode findNodePlace(TreeNode node, int val) {
        if(node == null) return node;
        if(node.val > val) {
            if(node.left!=null) {
                return findNodePlace(node.left,val);
            } else {
                return node;
            }
        } else {
            if(node.right!=null) {
                return findNodePlace(node.right,val);
            } else {
                return node;
            }
        }
    }

    public TreeNode insertIntoBST(TreeNode root, int val) {
        if(root == null) return new TreeNode(val);
        TreeNode node = findNodePlace(root,val);
        if(node.val > val) node.left = new TreeNode(val);
        else node.right = new TreeNode(val);
        return root;
    }
}