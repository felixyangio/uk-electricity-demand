package TreeNode;

import java.util.ArrayList;
import java.util.List;

public class LeetCode_145 {
    class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    List<Integer> res = new ArrayList<>();

    public List<Integer> postorderTraversal(TreeNode root){
        dfs(root);
        return res;
    }

    public void dfs(TreeNode root){
        if (root == null) {
            return;
        }

        dfs(root.left);
        dfs(root.right);
        res.add(root.val);
    }
}

