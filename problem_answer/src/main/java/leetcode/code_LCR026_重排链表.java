package leetcode;

import leetcode.util.ListNode;
import leetcode.util.ShowUtil;

public class code_LCR026_重排链表 {
    public static void main(String[] args) {
        ListNode listNode = ListNode.createListNode(new int[]{1,2,3,4,5});
        new code_LCR026_重排链表().reorderList(listNode);
        ShowUtil.showNode(listNode);
    }
    public void reorderList(ListNode head) {
        if(head == null){
            return;
        }
        ListNode lf = head;
        ListNode next = head.next;
        while(next != null && next.next != null){
            lf = lf.next;
            next = next.next.next;
        }
        next = lf.next;
        lf.next = null;
        lf = next;
        // 反转next;
        if(lf == null){
            return;
        }
        ListNode oldHead = lf.next;
        ListNode rf = lf;
        rf.next = null;
        while(oldHead != null){
            ListNode newHead = oldHead.next;
            oldHead.next = rf;
            rf = oldHead;
            oldHead = newHead;
        }
        lf = head;
        while(lf != null && rf != null){
            ListNode lnext = lf.next;
            ListNode rnext = rf.next;
            lf.next = rf;
            rf.next = lnext;
            lf = lnext;
            rf = rnext;
        }
    }
}
