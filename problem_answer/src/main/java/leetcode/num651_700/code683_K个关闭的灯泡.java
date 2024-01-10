package leetcode.num651_700;

import kotlin.math.UMathKt;

import java.util.Arrays;
import java.util.Comparator;

public class code683_K个关闭的灯泡 {

    // 方法1 : 排序加区间匹配 -> 有点笨 效果太差 .
    public int kEmptySlots(int[] bulbs, int k) {
        int[][] dataInfo = new int[bulbs.length][2];
        for(int a=0;a<bulbs.length;a++){
            dataInfo[a][0] = a ;
            dataInfo[a][1] = bulbs[a];
        }
        // 基于灯数从小大大排序
        Arrays.sort(dataInfo, new Comparator<int[]>() {
            @Override
            public int compare(int[] o1, int[] o2) {
                return o1[1]-o2[1];
            }
        });
        int left = 0 , right = 1, minDay=Integer.MAX_VALUE;
        int ans = Integer.MAX_VALUE;
        while(right<dataInfo.length){
            if (right-left-1<k){
                // 取最大区间的最小值
                minDay = Math.min(minDay,dataInfo[right++][0]);
            }else{
                if(minDay>Math.max(dataInfo[left][0],dataInfo[right][0])){
                    ans = Math.min(ans,Math.max(dataInfo[left][0], dataInfo[right][0])+1);
                    minDay=dataInfo[right][0];
                    left++;right++;
                }else{
                    while(dataInfo[left][0]!=minDay){
                        left++;
                    }
                    // todo right - 1 , 这个地方需要特殊处理一下 .
                    if (right-1==left){
                        minDay = Integer.MAX_VALUE;
                    }else{
                        minDay = dataInfo[right][0];
                        for(int a=left+1;a<right;a++){
                            minDay = Math.min(minDay,dataInfo[a][0]);
                        }
                    }
                }
            }
        }
        return ans==Integer.MAX_VALUE?-1:ans;
    }

    // 方法2  todo 优化一下 , 使用队列获取最小值
    public int kEmptySlotsV2(int[] bulbs, int k) {
        if (bulbs.length<k+2){
            return -1;
        }
        int[][] dataInfo = new int[bulbs.length][2];
        for(int a=0;a<bulbs.length;a++){
            dataInfo[a][0] = a ;
            dataInfo[a][1] = bulbs[a];
        }
        // 基于灯数从小大大排序
        Arrays.sort(dataInfo, new Comparator<int[]>() {
            @Override
            public int compare(int[] o1, int[] o2) {
                return o1[1]-o2[1];
            }
        });
        int left = 0 , right = k+1;
        int[] kList = new int[9000];int kEnd = 0;int kStart = 0;
        for (int start = left+1;start<=right-1;start++){
            if(kEnd==0) {
                kList[kEnd++] = dataInfo[start][0];
            }else{
                while (kEnd>0&&kList[kEnd-1]>dataInfo[start][0]) {
                    kEnd--;
                }
                kList[kEnd++] = dataInfo[start][0];
            }
        }
        int ans = Integer.MAX_VALUE;
        while(right<dataInfo.length){
            if(kList[kStart]>Math.max(dataInfo[left][0],dataInfo[right][0])){
                ans = Math.min(ans,Math.max(dataInfo[left][0], dataInfo[right][0])+1);
            }
            left++;
            if (dataInfo[left][0]==kList[kStart]){
                kStart++;
            }
            while (kEnd>kStart && kList[kEnd-1]>dataInfo[right][0]) {
                kEnd--;
            }
            kList[kEnd++] = dataInfo[right][0];
            right++;
        }
        return ans==Integer.MAX_VALUE?-1:ans;
    }

    public static void main(String[] args) {
        System.out.println( new code683_K个关闭的灯泡().kEmptySlotsV2(
                new int[]{9,1,4,2,8,7,5,3,6,10}, 3
        ));
    }
}
