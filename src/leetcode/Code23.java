package leetcode;

public class Code23 {
    public static void main(String[] args) {
        int num= 2;
        ListNode[] listNodes = new ListNode[num];
        for (int a=0;a<num;a++){
            listNodes[a]=ListNode.createListNode(ListNode.createArray(a));
        }
        ListNode listNode = new Code23().mergeKLists(listNodes);
        ListNode.showListNode(listNode);
    }
    public ListNode mergeKLists(ListNode[] lists) {
        return partion(lists,0,lists.length-1);
    }

    public ListNode mergeKLists2(ListNode[] lists) {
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
    public ListNode partion(ListNode[] lists,int s,int e){
        if(s==e){
            return lists[s];
        }
        if(s<e){
            int q=(s+e)/2;
            ListNode l1=partion(lists,s,q);
            ListNode l2=partion(lists,q+1,e);
            return merge(l1,l2);
        }else{
            return null;
        }
    }
    public ListNode merge(ListNode l1,ListNode l2){
        return mergeKLists2(new ListNode[]{l1,l2});
    }
}
