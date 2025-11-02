package data.code2025_10_30;

import leetcode.util.ListNode;

public class code1526_形成目标数组的子数组最少增加次数 {
    public int minNumberOperations(int[] target) {
        int ans = 0;
        int index = 0;
        int beforeNum = 0;
        while(index<target.length){
            int base = 0;
            while(index<target.length && target[index]>=beforeNum){
                beforeNum = target[index];
                index++;
            }
            ans+=beforeNum-base;
            while(index<target.length && target[index]<=beforeNum){
                beforeNum = target[index];
                index++;
            }
        }
        return ans;
    }

    public ListNode modifiedList(int[] nums, ListNode head) {
        int[] map  = new int[100001];
        for(int i=0; i<nums.length; i++){
            map[nums[i]]++;
        }
        ListNode beforeNode = new ListNode(0);
        beforeNode.next = head;
        ListNode myHead = beforeNode;
        while(head!=null){
            if(map[head.val]!=0){
                head = head.next;
                beforeNode.next = head;
                continue;
            }
            head = head.next;
            beforeNode = beforeNode.next;
        }
        return myHead.next;

    }
}
