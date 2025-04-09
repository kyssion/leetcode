package leetcode;

import leetcode.util.ListNode;

public class codeLCR027_回文链表 {
    public boolean isPalindrome(ListNode head) {
        if(head == null || head.next == null){
            return true;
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
            return false;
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
           if (lf.val != rf.val){
               return false;
           }
           lf = lf.next;
           rf = rf.next;
        }
        return lf ==null || lf.next == null;
    }
}
