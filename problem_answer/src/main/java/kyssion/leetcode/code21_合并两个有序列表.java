package kyssion.leetcode;

import kyssion.leetcode.util.ListNode;

public class code21_合并两个有序列表 {
    public static void main(String[] args) {
        ListNode listNode = new code21_合并两个有序列表().mergeTwoLists2(
                ListNode.createListNode(new int[]{
                        1, 2, 3, 4, 5, 6, 7, 8, 9, 10
                }), ListNode.createListNode(new int[]{
                        1, 2, 3, 4, 5
                })
        );
        ListNode.showListNode(listNode);
    }

    /**
     * 通过新的ListNode实现
     *
     * @param l1
     * @param l2
     * @return
     */
    public ListNode mergeTwoLists(ListNode l1, ListNode l2) {
        ListNode start = new ListNode(-1);
        ListNode head = start;
        while (l1 != null && l2 != null) {
            if (l1.val > l2.val) {
                start.next = l2;
                l2 = l2.next;
                start = start.next;
                start.next = null;
            } else {
                start.next = l1;
                l1 = l1.next;
                start = start.next;
                start.next = null;
            }
        }
        if (l1 != null) {
            start.next = l1;
        }
        if (l2 != null) {
            start.next = l2;
        }
        return head.next;
    }

    /**
     * 通过新的ListNode实现
     *
     * @param l1
     * @param l2
     * @return
     */
    public ListNode mergeTwoLists2(ListNode l1, ListNode l2) {
        ListNode returnNode = l1.val < l2.val ? l1 : l2;
        ListNode item1 = returnNode;
        ListNode item2 = l1.val < l2.val ? l2 : l1;
        while (item1.next != null && item2 != null) {
            if (item1.next.val > item2.val) {
                ListNode item2Next = item2.next;
                item2.next = item1.next;
                item1.next = item2;
                item2 = item2Next;
                item1 = item1.next;
            } else {
                ListNode item2Next = item2.next;
                item2.next=item1.next.next;
                item1.next=item2;
                item1=item2;
                item2=item2Next;
            }
        }
        return returnNode;
    }
}