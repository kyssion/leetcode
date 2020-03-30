package leetcode.num851_900;

import leetcode.util.ListNode;

/**
 * 基本方法 1 2 进位方法
 */
public class code876_链表的中间节点 {
    class Solution {
        /**
         * 向前取整
         * @param head
         * @return
         */
        public ListNode middleNode(ListNode head) {
            ListNode listNode = head;
            ListNode listNode1 = head;
            while(listNode1.next!=null&&listNode1.next.next!=null){
                listNode = listNode.next;
                listNode1 = listNode1.next.next;
            }
            return listNode;
        }/**
         * 向前后取整
         * @param head
         * @return
         */
        public ListNode middleNode2(ListNode head) {
            ListNode listNode = head;
            ListNode listNode1 = head;
            while(listNode1.next!=null&&listNode1.next.next!=null){
                listNode = listNode.next;
                listNode1 = listNode1.next.next;
            }
            return listNode;
        }

    }
}
