package leetcode.num1001_1100;

import leetcode.util.ListNode;

public class code1004_最大连续1的个数3 {

    public static void main(String[] args) {
        new code1004_最大连续1的个数3().longestOnes(
                new int[]{
                        0,0,1,1,0,0,1,1,1,0,1,1,0,0,0,1,1,1,1
                },3
        );
    }

    public int longestOnes(int[] arr, int k) {
        if (arr.length==0){
            return 0;
        }
        int now = 0;
        int max = 0;
        int has = k;
        int start = 0;
        int end = 0;
       while(end<arr.length){
           if(arr[end]==1){
               now++;
           }else{
               if(has>0){
                   has--;
                   now++;
               }else{
                   if(k==0){
                       now=0;
                   }else{
                       while(start<end){
                           now--;
                           if(arr[start]==0){
                               start++;
                               k++;
                               break;
                           }
                           start++;
                       }
                   }
               }
           }
           end++;
           max = Math.max(now,max);
       }
        return max;
    }


    public int longestOnes3(int[] arr,int k){
        int use = 0;
        int now = 0;
        int max = 0;
        for (int i=0,j=0;i<arr.length;i++){
            now++;
            if( arr[i] == 0){
                use++;
            }
            while(use>k){
                if(arr[j]==0){
                    use--;
                }
                now--;
                j++;
            }
            max = Math.max(now,max);
        }
        return max;
    }

    public int longestOnes2(int[] A, int K) {
        int n = A.length;
        int cnt = 0;
        int ans = 0;
        for(int i = 0,j = 0;i < n;i++) {
            if(A[i] == 0) cnt++;
            //k 用了多少 和你没有关系，只要看是否满足边界就行了
            while(cnt > K) {
                if(A[j] == 0) cnt--;
                j++;
            }
            ans = Math.max(i - j + 1, ans);
        }
        return ans;
    }
}
