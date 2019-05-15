package kyssion.leetcode;

import kyssion.leetcode.util.ListNode;

public class code82_删除列表中的重复元素2 {

    public static void main(String[] args) {
        ListNode node = ListNode.createListNode(new int[]{
                0,0,1, 1, 2, 2, 3, 3, 3, 4, 4, 5,5
        });
        node = new code82_删除列表中的重复元素2().deleteDuplicates(node);
        ListNode.showListNode(node);
    }

    public ListNode deleteDuplicates(ListNode head) {
        ListNode start = new ListNode(-1);
        start.next = head;
        head = start;
        ListNode before = start;
        ListNode item = start.next;

        boolean needDelte = false;
        while (item != null) {
            if (before != start && before.val == item.val) {
                needDelte = true;
            } else {
                if (needDelte) {
                    head.next = item;
                    needDelte = false;
                } else if (before != start) {
                    head = head.next;
                }
            }
            before = before.next;
            item = item.next;
        }
        if (needDelte) {
            head.next = item;
        }
        return start.next;
    }

    /**
     * 使用向后搜索的方法进行查找
     * @param head
     * @return
     */
    public ListNode deleteDuplicates2(ListNode head) {
        ListNode prehead=new ListNode(-1);
        ListNode p=prehead;
        while(head!=null){
            if(head.next==null || head.next.val!=head.val){
                p.next=head;
                p=head;
            }
            while(head.next!=null && head.next.val==head.val){
                head=head.next;
            }

            head=head.next;
        }
        p.next=null;
        return prehead.next;
    }
}
