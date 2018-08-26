package leetcode;

import java.util.ArrayList;
import java.util.List;

public class Code25 {
    public static void main(String[] args) {
        List<Integer> list = ListNode.createArr(
                new Code25().reverseKGroup(ListNode.createListNode(new int[]{1,2,3,4,5}),2)
        );
        for (Integer i:list){
            System.out.print(i+" ");
        }
        System.out.println();
    }


    public ListNode reverseKGroup2(ListNode head, int k) {
        return new ListNode(-1);
    }

    public ListNode reverseKGroup(ListNode head, int k) {
        if (head==null||getNodeList(head)<k){
            return head;
        }
        ListNode init = new ListNode(-1);
        ListNode before = init;
        ListNode vHead = head;
        while(before!=null){
            ArrayList<ListNode> needChangeNode = new ArrayList<>();
            for(int a=0;a<k&&vHead!=null;a++){
                needChangeNode.add(vHead);
                vHead=vHead.next;
            }
            if(needChangeNode.size()==k) {
                ListNode newHead = reverseNodeList(needChangeNode);
                before.next = newHead;
                before = needChangeNode.get(0);
            }else{
                break;
            }
        }
        return init.next;
    }

    private int getNodeList(ListNode head) {
        ListNode vHead=head;
        int a=0;
        while(vHead!=null){
            vHead=vHead.next;
            a++;
        }
        return a;
    }

    public ListNode reverseNodeList(List<ListNode> listNodes){
        for (int a=0;a<listNodes.size();a++){
            ListNode item = listNodes.get(a);
            if(a==0){
                item.next=listNodes.get(listNodes.size()-1).next;
            }else{
                item.next=listNodes.get(a-1);
            }
        }
        return listNodes.get(listNodes.size()-1);
    }
}
