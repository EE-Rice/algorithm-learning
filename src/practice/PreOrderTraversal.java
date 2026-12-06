package practice;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

// 二叉树的先序遍历
// leetcode144
// https://leetcode.cn/problems/binary-tree-preorder-traversal/submissions/762715564/

public class PreOrderTraversal {

    public class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode() {}

        TreeNode(int x) { val = x; }

        TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }

    /// 递归方式
    class Solution1 {
        public List<Integer> preorderTraversal(TreeNode root) {
            List<Integer> res = new ArrayList<>();
            preorder(root, res);
            return res;
        }

        private void preorder(TreeNode root, List<Integer> arr) {
            if (root == null) {
                return;
            }
            arr.add(root.val);
            preorder(root.left, arr);
            preorder(root.right, arr);
        }
    }

    /// 非递归方式
    class Solution2 {
        public List<Integer> preorderTraversal(TreeNode root) {
            List<Integer> res = new ArrayList<>();
            Deque<TreeNode> stack = new ArrayDeque<>();
            TreeNode cur = root;

            while (!stack.isEmpty() || cur != null) {
                if (cur != null) {
                    stack.push(cur);
                    res.add(cur.val);
                    cur = cur.left;
                } else {
                    cur = stack.pop();
                    cur = cur.right;
                }
            }
            return res;
        }
    }

}
