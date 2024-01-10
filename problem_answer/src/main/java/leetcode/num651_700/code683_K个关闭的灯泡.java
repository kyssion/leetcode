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

    public static void main(String[] args) {
        System.out.println( new code683_K个关闭的灯泡().kEmptySlots(
                new int[]{1,2,3,4,5,7,6}, 1
        ));
    }
}
