package data.code2026;

import java.util.*;

public class code3666_使二进制字符串全为1的最少操作次数 {
    public static void main(String[] args) {
        System.out.println(new code3666_使二进制字符串全为1的最少操作次数().minOperations(
                "110000000000000", 9
        ));
    }

    public int minOperations(String s, int k) {
        int tryNum  = 0;
        for(int i = 0; i < s.length(); i++){
            if(s.charAt(i) == '0'){
                tryNum++;
            }
        }
        int len = s.length();
        int[] queue = new int[s.length()+1];
        boolean[] visited = new boolean[s.length()+1];
        int left = 0;
        int right  = 0;
        queue[right++] =0;
        visited[0] = true;
        int step = -1;
        while(left<right){
            step++;
            int min =Integer.MAX_VALUE;
            int max = 0;
            while(left<right){
                int c = queue[left];
                if(c == tryNum){
                    return step;
                }
                int tryMin = c>=k?c-k:k-c;
                int tryMax = (len-c)>=k?c+k:c+len-c-k+(len-c);
                min = Math.min(min,tryMin);
                max = Math.max(max,tryMax);
                left++;
            }
            while(min<=max){
                if(visited[min]){
                    min = min+2;
                    continue;
                }
                queue[right++]=min;
                visited[min]=true;
                min+=2;
            }
        }
        return -1;
    }
//
//    public int getArrs(int nums0,int nums1,int k,int[] queue,boolean[] isAdd,int right){
//        int i = Math.max(0,k-nums0);
//        while(i<=nums1&&i<=k){
//            int now = (nums0-(k-i)+i);
//            i++;
//            if(isAdd[now]){
//                continue;
//            }
//            isAdd[now] = true;
//            queue[right++] = now;
//        }
//        return right;
//    }
}
