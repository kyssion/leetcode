package kyssion.leetcode.num300_350;

import kyssion.leetcode.util.ListNode;

public class code328_奇偶链表 {

    public static void main(String[] args) {
        ListNode listNode = ListNode.createListNode(
                new int[]{
                        1,2,3
                }
        );
        listNode = new code328_奇偶链表().oddEvenList(listNode);
        System.out.println();
    }

    public ListNode oddEvenList(ListNode head) {
        if (head == null) {
            return null;
        }
        ListNode jiNode = head;
        ListNode ouNode = head.next;
        while (ouNode != null && ouNode.next != null) {

            ListNode nextOu = ouNode.next.next;
            ListNode nextJi = ouNode.next;

            ListNode oldJiNext = jiNode.next;
            jiNode.next = nextJi;
            nextJi.next = oldJiNext;
            jiNode = nextJi;

            ouNode.next = nextOu;
            ouNode = nextOu;
        }
        return head;
    }
}

