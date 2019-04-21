package kyssion.leetcode;

import kyssion.leetcode.util.ListNode;
import leetcode.Code23;

/**
 * 合并 k 个排序链表，返回合并后的排序链表。请分析和描述算法的复杂度。
 * <p>
 * 示例:
 * <p>
 * 输入:
 * [
 * 1->4->5,
 * 1->3->4,
 * 2->6
 * ]
 * 输出: 1->1->2->3->4->4->5->6
 */
public class code23_N个链表合并 {
    public static void main(String[] args) {
        int num = 2;
        ListNode[] listNodes = new ListNode[num];
        for (int a = 0; a < num; a++) {
            listNodes[a] = ListNode.createListNode(ListNode.createArray(a));
        }
        ListNode listNode = new code23_N个链表合并().mergeKLists2(listNodes);
        ListNode.showListNode(listNode);
    }

    /**
     * 一般思路,for循环遍历获取数据
     * 事件复杂度 n*length1+(n-1)*length2+...+1*lengthn
     *
     * @param lists
     * @return
     */
    public ListNode mergeKLists(ListNode[] lists) {
        ListNode head = new ListNode(-1);
        ListNode item = head;
        while (true) {
            int minItemVal = Integer.MAX_VALUE;
            ListNode minItem = null;
            int index = -1;
            for (int a = 0; a < lists.length; a++) {
                if (lists[a] != null && lists[a].val < minItemVal) {
                    minItem = lists[a];
                    minItemVal = lists[a].val;
                    index = a;
                }
            }
            if (minItem == null) {
                break;
            }
            lists[index] = minItem.next;

            minItem.next = item.next;
            item.next = minItem;
            item = minItem;
        }
        return head.next;
    }

    /**
     * 使用小顶堆来事实现优化
     * 事件复杂读 lengthALL*log2(n)
     *
     * @param lists
     * @return
     */
    public ListNode mergeKLists2(ListNode[] lists) {
        ListNode head = new ListNode(-1);
        ListNode nowNode = head;
        lists = buildMixState(lists);
        int lastIndex = lists.length;
        while (lists[0] != null) {
            nowNode.next = lists[0];
            nowNode = nowNode.next;
            if (lists[0] == null) {
                lists[0] = lists[lastIndex - 1];
                lastIndex--;
                rebuild2(lists, lastIndex);
            }
        }
        return head.next;
    }

    private void rebuild2(ListNode[] lists, int length) {
        int a = 0;
        ListNode item = lists[a];
        while (a < length) {

            if (lists[a].val < Math.min(lists[(a + 1) * 2 - 1].val, lists[(a + 1) * 2].val)) {
                return;
            }

            if (lists[a].val > lists[(a + 1) * 2 - 1].val) {
                lists[a] = lists[(a + 1) * 2 - 1];
                a = (a + 1) * 2 - 1;
            }

            if (lists[a].val > lists[(a + 1) * 2].val) {
                lists[a] = lists[(a + 1) * 2];
                a = (a + 1) * 2;
            }
            lists[a] = item;
        }
    }

    /**
     * 正向构建小顶堆
     *
     * @param lists
     * @return
     */
    private ListNode[] buildMixState(ListNode[] lists) {
        ListNode node = null;
        int changeIndex = 0;
        for (int a = 0; a < lists.length; a++) {
            changeIndex = a;
            if (lists[a].val > lists[(a + 1) * 2 - 1].val) {
                changeIndex = (a + 1) * 2 - 1;
            }
            if (lists[a].val > lists[(a + 1) * 2].val) {
                changeIndex = (a + 1) * 2;
            }
            if (changeIndex != a) {
                node = lists[changeIndex];
                lists[changeIndex] = lists[a];
                lists[a] = node;
                rebuild(lists, a);
            }
        }
        return lists;
    }

    private void rebuild(ListNode[] lists, int a) {
        ListNode node = null;
        while (a >= 0) {
            int parentIndex = a % 2 == 0 ? a / 2 : a / 2 + 1;
            if (lists[parentIndex].val > lists[a].val) {
                node = lists[parentIndex];
                lists[parentIndex] = lists[a];
                lists[a] = node;
                a = parentIndex;
            } else {
                return;
            }
        }
    }


    /**
     * 分治方法实现优化 时间复杂度
     * lengthALL*Log2(n)
     * 理解一下为什么这个比第一种方法快
     *
     * @param lists
     * @return
     */
    public ListNode mergeKLists3(ListNode[] lists) {
        return partion(lists, 0, lists.length - 1);
    }

    public ListNode partion(ListNode[] lists, int s, int e) {
        if (s == e) {
            return lists[s];
        }
        if (s < e) {
            int q = (s + e) / 2;
            ListNode l1 = partion(lists, s, q);
            ListNode l2 = partion(lists, q + 1, e);
            return merge(l1, l2);
        } else {
            return null;
        }
    }

    public ListNode merge(ListNode l1, ListNode l2) {
        return mergeKLists(new ListNode[]{l1, l2});
    }
}
