package leetcode.num101_150;

import leetcode.util.Node;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class code138_附带随机指针的链表 {

    public static void main(String[] args) {
        Node head = new Node(-1);
        Node next1 = new Node(7);
        Node next2 = new Node(13);
        Node next3 = new Node(11);
        Node next4 = new Node(10);
        Node next5 = new Node(1);
        next1.random = null;
        next2.random = next1;
        next3.random = next5;
        next4.random = next3;
        next5.random = next1;
        head.next = next1;
        next1.next= next2;
        next2.next = next3;
        next3.next = next4;
        next4.next = next5;
        Node item = new code138_附带随机指针的链表().copyRandomList(head.next);
    }

    /**
     * 双向map
     * @param head
     * @return
     */
    public Node copyRandomList(Node head) {
        List<Integer> list = new ArrayList<>();
        Map<Node,Integer> itemIndexMap = new HashMap<>();
        Node start = head;
        int index = 0;
        while(start!=null){
            itemIndexMap.put(start,index++);
            start = start.next;
        }
        start = head;
        while(start!=null){
            if(start.random==null){
                list.add(-1);
            }else{
                Integer i = itemIndexMap.get(start.random);
                list.add(i==null?-1:i);
            }
            start= start.next;
        }
        start = head;
        Node newHead = new Node(-1);
        Node newStart = newHead;
        index = 0;
        List<Node> newIndex = new ArrayList<>();
        while(start!=null){
            newStart.next = new Node(start.val);
            newIndex.add(newStart.next);
            newStart = newStart.next;
            start= start.next;
        }
        start = newHead.next;
        for (int p : list){
            if(p==-1){
                start = start.next;
                continue;
            }
            start.random = newIndex.get(p);
            start = start.next;
        }
        return newHead.next;
    }

    //TODO 这个思路非常牛叉啊 , 链表地址的灵活运用 ,  利用交叉来重用之前的链接状态和非常巧妙

    /*
    // Definition for a Node.
    class Node {
        public int val;
        public Node next;
        public Node random;

        public Node() {}

        public Node(int _val,Node _next,Node _random) {
            val = _val;
            next = _next;
            random = _random;
        }
    };
    */
    public class Solution {
        public Node copyRandomList(Node head) {

            if (head == null) {
                return null;
            }

            // Creating a new weaved list of original and copied nodes.
            Node ptr = head;
            while (ptr != null) {

                // Cloned node
                Node newNode = new Node(ptr.val);

                // Inserting the cloned node just next to the original node.
                // If A->B->C is the original linked list,
                // Linked list after weaving cloned nodes would be A->A'->B->B'->C->C'
                newNode.next = ptr.next;
                ptr.next = newNode;
                ptr = newNode.next;
            }

            ptr = head;

            // Now link the random pointers of the new nodes created.
            // Iterate the newly created list and use the original nodes' random pointers,
            // to assign references to random pointers for cloned nodes.
            while (ptr != null) {
                ptr.next.random = (ptr.random != null) ? ptr.random.next : null;
                ptr = ptr.next.next;
            }

            // Unweave the linked list to get back the original linked list and the cloned list.
            // i.e. A->A'->B->B'->C->C' would be broken to A->B->C and A'->B'->C'
            Node ptr_old_list = head; // A->B->C
            Node ptr_new_list = head.next; // A'->B'->C'
            Node head_old = head.next;
            while (ptr_old_list != null) {
                ptr_old_list.next = ptr_old_list.next.next;
                ptr_new_list.next = (ptr_new_list.next != null) ? ptr_new_list.next.next : null;
                ptr_old_list = ptr_old_list.next;
                ptr_new_list = ptr_new_list.next;
            }
            return head_old;
        }
    }

}
