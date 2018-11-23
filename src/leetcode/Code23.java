package leetcode;

public class Code23 {
    public static void main(String[] args) {
        int num= 10;
        ListNode[] listNodes = new ListNode[num];
        for (int a=0;a<num;a++){
            listNodes[a]=ListNode.createListNode(ListNode.createArray(a));
        }
        ListNode listNode = new Code23().mergeKLists(listNodes);
        ListNode.showListNode(listNode);
    }

    public ListNode mergeKLists(ListNode[] lists) {
        ListNode head = new ListNode(-1);
        ListNode item = head;
        while(true){
            int minItemVal = Integer.MAX_VALUE;
            ListNode minItem = null;
            int index = -1;
            for (int a=0;a<lists.length;a++){
                if(lists[a] != null&&lists[a].val<minItemVal){
                    minItem = lists[a];
                    minItemVal=lists[a].val;
                    index = a;
                }
            }
            if(minItem==null) {
                break;
            }
            lists[index]=minItem.next;

            minItem.next=item.next;
            item.next = minItem;
            item = minItem;
        }
        return head.next;
    }
}
