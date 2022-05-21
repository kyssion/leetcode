package leetcode.num1_50;

import leetcode.util.ListNode;

/**
 * 给出两个 非空 的链表用来表示两个非负的整数。其中，它们各自的位数是按照 逆序 的方式存储的，并且它们的每个节点只能存储 一位 数字。
 * <p>
 * 如果，我们将这两个数相加起来，则会返回一个新的链表来表示它们的和。
 * <p>
 * 您可以假设除了数字 0 之外，这两个数都不会以 0 开头。
 * <p>
 * 示例：
 * <p>
 * 输入：(2 -> 4 -> 3) + (5 -> 6 -> 4)
 * 输出：7 -> 0 -> 8
 * 原因：342 + 465 = 807
 */
public class code2_两数相加 {
    /**
     * 非递归写法
     *
     * @param l1
     * @param l2
     * @return
     */
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        int before = 0;
        ListNode head = new ListNode(-1);
        ListNode index = head;
        while (l1 != null || l2 != null) {
            int value1 = l1 == null ? 0 : l1.val;
            int value2 = l2 == null ? 0 : l2.val;
            ListNode item = new ListNode(value1 + value2 + before);
            before = item.val / 10;
            item.val %= 10;
            index.next = item;
            index = item;
            l1 = l1 == null ? null : l1.next;
            l2 = l2 == null ? null : l2.next;
        }
        if (before != 0) {
            index.next = new ListNode(before);
        }
        return head.next;
    }

    /**
     * 递归写法
     *
     * @param l1
     * @param l2
     * @return
     */
    public ListNode addTwoNumbers2(ListNode l1, ListNode l2) {
        return createListNode(l1, l2, 0);
    }

    public ListNode createListNode(ListNode l1, ListNode l2, int before) {
        ListNode head = null;
        if (l1 != null || l2 != null || before != 0) {
            int value1 = l1 == null ? 0 : l1.val;
            int value2 = l2 == null ? 0 : l2.val;
            int carry = value1 + value2 + before;
            head = new ListNode(carry % 10);
            head.val = carry % 10;
            before = carry / 10;
            ListNode l1Next = l1 != null ? l1.next : null;
            ListNode l2Next = l2 != null ? l2.next : null;
            head.next = createListNode(l1Next, l2Next, before);
        }
        return head;
    }


    // 构建参数
    public ListNode addTwoNumbersV3(ListNode l1, ListNode l2) {
        ListNode base = new ListNode(0);
        ListNode ans = base;
        int speed = 0;
        while (l1 != null || l2 != null || speed != 0) {
            int num = (l1 == null ? 0 : l1.val) + (l2 == null ? 0 : l2.val) + speed;
            speed = num >= 10 ? 1 : 0;
            num = num % 10;
            ans.next = new ListNode(num);
            ans = ans.next;
            l1 = l1 == null ? null : l1.next;
            l2 = l2 == null ? null : l2.next;
        }
        return base.next;
    }

}
