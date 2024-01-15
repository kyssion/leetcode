package test;

import leetcode.util.ListNode;

public class TestItem {

    public static void main(String[] args) {
        ListNode.showListNode(new TestItem().deleteDuplicates(ListNode.createListNode(new int[]{1,2,2})));
    }

    public ListNode deleteDuplicates(ListNode head){
        ListNode ans = new ListNode(0);
        ListNode item = ans;
        while(head != null) {
            if (head.next == null || head.val != head.next.val) {
                item.next = head;item = head;head = head.next;
                continue;
            }
            while(head.next != null && head.val == head.next.val){
                head = head.next;
            }
            head =head.next;item.next = head;
        }
        return ans.next;
    }

    public ListNode deleteDuplicatesV2(ListNode head) {
        if (head == null){
            return head;
        }
       ListNode ans = new ListNode(0);
       ans.next = head;
       ListNode now = head;
       ListNode next = head.next;
       ListNode before = ans;
       while(next != null){
           if (now.val != next.val){
               before = now;
               now = next;
               next = next.next;
           }else{
               while(next != null && now.val == next.val){
                   next = next.next;
               }
               before.next = next;
               now = next;
               next = next==null? null:next.next;
           }
       }
       return  ans.next;
    }


        public ListNode deleteDuplicatesV1(ListNode head) {
        if (head== null){
            return head;
        }
        ListNode nowNode = head;
        ListNode nextNode = head.next;
        while(nextNode != null){
            if(nowNode.val == nextNode.val){
                nextNode = nextNode.next;
                nowNode.next = nextNode;
                continue;
            }
            nowNode = nowNode.next;
            nextNode = nextNode.next;

        }
        return head;
    }

    public int minDistance(String word1, String word2) {
        int[][] dp =new int[word1.length()+1][word2.length()+1];
        for(int a=0;a<dp[0].length;a++){
            if(a<=word2.length()){
                dp[0][a] = a;
            }else{
                dp[0][a] = word2.length();
            }
        }
        for (int a=1;a<word1.length();a++){
            for (int b=1;b<word2.length();b++){
                dp[a][b]  = Math.max(a,b);
                //增加
                dp[a][b]  = Math.min(dp[a][b-1]+1,dp[a][b]);
                //删除
                dp[a][b] = Math.min(dp[a-1][b]+1,dp[a][b]);
                //替换
                dp[a][b] = Math.min(dp[a-1][b-1]+(word1.charAt(a)==word2.charAt(b)?0:1),dp[a][b]);
            }
        }
        return dp[word1.length()][word2.length()];
    }
}
