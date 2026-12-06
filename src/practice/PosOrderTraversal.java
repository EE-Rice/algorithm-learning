package practice;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

// leetcode145：二叉树的后序遍历
// https://leetcode.cn/problems/binary-tree-postorder-traversal/description/
public class PosOrderTraversal {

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
        public List<Integer> postorderTraversal(TreeNode root) {
            List<Integer> res = new ArrayList<>();
            posorder(root, res);
            return res;
        }

        private void posorder(TreeNode root, List<Integer> arr) {
            if (root == null) {
                return;
            }
            posorder(root.left, arr);
            posorder(root.right, arr);
            arr.add(root.val);
        }
    }

    /// 非递归解法
    // 用两个栈的方法：需要收集所有节点，最后逆序弹出，额外空间复杂度为O(n)
    // 中->collect,左->stack,右->stack,stack.head->collect
    // 入collect的顺序：中右左
    class Solution2 {
        public List<Integer> postorderTraversal(TreeNode root) {
            ArrayList<Integer> res = new ArrayList<>();
            // ArrayDeque不能存null
            // ArrayDeque 在出队/弹栈时，是通过返回 null 来表示队列/栈为空的
            if (root == null) {
                return res;
            }

            Deque<TreeNode> stack = new ArrayDeque<>();
            Deque<TreeNode> collect = new ArrayDeque<>();

            // 复用root变量用于遍历
            // TreeNode cur = root;
            // stack.push(cur);
            stack.push(root);
            while(!stack.isEmpty()) {
                root = stack.pop();
                collect.push(root);
                if (root.left != null) {
                    stack.push(root.left);
                }
                if (root.right != null) {
                    stack.push(root.right);
                }
            }
            while(!collect.isEmpty()) {
                res.add(collect.pop().val);
            }
            return res;
        }
    }

    // 用一个栈的解法
    class Solution3 {
        public List<Integer> postorderTraversal(TreeNode root) {
            List<Integer> res = new ArrayList<>();

            if (root == null) {
                return res;
            }

            Deque<TreeNode> stack = new ArrayDeque<>();
            stack.push(root);

            // prev 记录上一个从栈中弹出并加入 res 的节点
            TreeNode prev = root;

            while (!stack.isEmpty()) {
                TreeNode cur = stack.peek();
                // // 如果存在左孩子，且左孩子没被访问过，且右孩子也没被访问过（防止从右孩子返回时误入左孩子）
                if (cur.left != null && cur.left != prev && cur.right != prev) { // cur.right != h很重要，可能当前节点左右子树都遍历结束了，又重新判断左孩子
                    stack.push(cur.left);
                } else if (cur.right != null && cur.right != prev) {
                    stack.push(cur.right);
                } else {
                    res.add(stack.pop().val);
                    prev = cur; // 更新前驱节点
                }
            }
            return res;
        }
    }

}

