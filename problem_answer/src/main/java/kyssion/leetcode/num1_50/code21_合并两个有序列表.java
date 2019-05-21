package kyssion.leetcode.num1_50;

import kyssion.leetcode.util.ListNode;

/**
 * 将两个有序链表合并为一个新的有序链表并返回。新链表是通过拼接给定的两个链表的所有节点组成的。
 *
 * 示例：
 *
 * 输入：1->2->4, 1->3->4
 * 输出：1->1->2->3->4->4
 */
public class code21_合并两个有序列表 {
    public static void main(String[] args) {
        ListNode listNode = new code21_合并两个有序列表().mergeTwoLists(
                ListNode.createListNode(new int[]{
                        1, 1, 2, 6, 6, 10
                }), ListNode.createListNode(new int[]{
                        1, 2, 3, 4, 5, 6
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
}