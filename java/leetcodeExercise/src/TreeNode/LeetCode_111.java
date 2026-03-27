package TreeNode;

public class LeetCode_111 {
    class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    public int minDepth(TreeNode root){
        if (root == null){
            return 0;
        }

        int left = 1 + minDepth(root.left);
        int right = 1 + minDepth(root.right);

        if ( left == 0 || right == 0){
            return 1 + left + right;
        }

        return 1 + Math.min(left, right);
    }
}
