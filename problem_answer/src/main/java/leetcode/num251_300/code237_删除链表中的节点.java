package leetcode.num251_300;

import leetcode.util.ListNode;

//草 , 把自己变成后面一个人然后还后面的人杀掉
public class code237_删除链表中的节点 {
    // node表示的是要删除的结点
    public void deleteNode(ListNode node) {
        // 因为无法访问前一个结点，所以可以把要删除的结点的后一个结点的值前移
        node.val = node.next.val;
        // 然后删除掉后一个结点
        node.next = node.next.next;
    }
}
