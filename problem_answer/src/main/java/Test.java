import leetcode.num51_100.Code78_子集;
import org.w3c.dom.NodeList;

public class Test {
    public static void main(String[] args) {
        ListNode header = new ListNode(0);
        header.next = new ListNode(1);
        header.next.next = new ListNode(2);
        header.next.next.next = new ListNode(2);
        header.next.next.next.next = new ListNode(4);

        ListNode node = new Test().addTwoNumbers(
                header
        );
        System.out.println();
    }

    public static class ListNode {
        public int val;
        public ListNode next;

        public ListNode(int x) {
            val = x;
        }
    }

    public ListNode addTwoNumbers(ListNode header) {
        ListNode ans = new ListNode(0);
        ans.next = header;
        ListNode before = ans;
        ListNode left;
        ListNode right;
        while(before.next != null){
            left = before.next;
            right = left.next;
            while(right != null && right.val == left.val){
                right = right.next;
            }
            left.next = right;
            before = before.next;
        }
        return ans.next;
    }
}
