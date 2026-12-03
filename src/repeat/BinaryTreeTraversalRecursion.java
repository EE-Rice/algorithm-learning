// package learn.tree.binary;
package repeat;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

// 二叉树的中序遍历
// leetcode94
// https://leetcode.cn/problems/binary-tree-inorder-traversal/submissions/762583072/
public class BinaryTreeTraversalRecursion {

    public static class TreeNode {
        public int val;
        public TreeNode left;
        public TreeNode right;

        public TreeNode(int val) { this.val = val; }
    }

    /// 递归方式：
    // res数组作为成员变量
    // 在 LeetCode 中，有时候同一个 Solution 对象会被复用来跑多个测试用例，成员变量会保留上一次测试的数据，导致结果出错
    class Solution {
        List<Integer> res = new ArrayList<>(); // 成员变量：类里面，方法外面，属于Solution对象本身

        public List<Integer> inorderTraversal(TreeNode root) {
            if (root == null) {
                // 不需要：res = null;
                // res在初始化new ArrayList<>()已经是空列表[]了
                return res;
            }

            // 直接调用，不用 if 判断左右子树是否为空，因为递归方法开头已经处理了null
            inorderTraversal(root.left);
            res.add(root.val);
            inorderTraversal(root.right);

            return res;
        }
    }

    // 将res定义在方法内部，使用辅助函数
    class Solution2 {
        public List<Integer> inorderTraversal(TreeNode root) {
            List<Integer> res = new ArrayList<>(); // 局部变量：方法内部，是inorderTraversal()方法的一次性变量，调用方法时分配栈帧创建，方法return结束后被销毁
            inorder(root, res);
            return res;
        }

        private void inorder(TreeNode root, List<Integer> res) {
            if (root == null) {
                return;
            }
            inorder(root.left, res);
            res.add(root.val);
            inorder(root.right, res);
        }
    }


    /// 非递归方式：手动维护栈
    class Solution3 {
        public List<Integer> inorderTraversal(TreeNode root) {
            List<Integer> res = new ArrayList<>();
            Deque<TreeNode> stack = new ArrayDeque<>();
            TreeNode cur = root;

            while (cur != null || !stack.isEmpty()) {
                // 一路向左：压栈
                while (cur != null) {
                    stack.push(cur);
                    cur = cur.left;
                }

                // 出栈：栈顶节点无左子树，弹出并添加到res中
                cur = stack.pop();
                res.add(cur.val);

                // 处理右子树
                // 若无右子树，弹出又一个栈顶（while循环的条件或）
                cur = cur.right;
            }

            return res;
        }
    }

    class Solution4 {
        public List<Integer> inorderTraversal(TreeNode root) {
            List<Integer> ans = new ArrayList<>();
            // 推荐使用 Deque 替代 Stack
            Deque<TreeNode> stack = new ArrayDeque<>();
            TreeNode curr = root;

            // 直接进入循环，不用外层判空
            while (curr != null || !stack.isEmpty()) {
                if (curr != null) {
                    stack.push(curr);    // 一直向左走，沿途节点入栈
                    curr = curr.left;
                } else {
                    curr = stack.pop();  // 左边走不通了，弹出栈顶
                    ans.add(curr.val);   // 访问节点（加入结果集）
                    curr = curr.right;   // 转向右子树
                }
            }
            return ans;
        }
    }
}
