package leetcode;

import leetcode.util.ListNode;
import leetcode.util.TreeNode;

public class code1367_二叉树中的链表 {
    public boolean isSubPath(ListNode head, TreeNode root) {
        if(head == null) return true;
        if(root == null) return false;
        if (head.val != root.val) {
            return isSubPath(head, root.left)|| isSubPath(head, root.right);
        }
        boolean ans = checkTree(head.next, root.left)|| checkTree(head.next, root.right);
        return ans || isSubPath(head, root.left)|| isSubPath(head, root.right);
    }
    public boolean checkTree(ListNode head, TreeNode root){
        if(head == null) return true;
        if(root == null) return false;
        if(head.val != root.val) return false;
        return checkTree(head.next, root.left)|| checkTree(head.next, root.right);
    }
}
