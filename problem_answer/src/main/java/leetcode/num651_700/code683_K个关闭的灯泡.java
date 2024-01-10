package leetcode.num651_700;

import kotlin.math.UMathKt;

import java.util.Arrays;
import java.util.Comparator;

public class code683_K个关闭的灯泡 {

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
                    minDay = dataInfo[right][0];
                    for(int a=left+1;a<right;a++){
                        minDay = Math.min(minDay,dataInfo[a][0]);
                    }
                }
            }
        }
        return ans==Integer.MAX_VALUE?-1:ans;
    }

    public static void main(String[] args) {
        System.out.println( new code683_K个关闭的灯泡().kEmptySlots(
                new int[]{90,38,67,70,99,63,71,55,96,7,97,15,73,4,77,35,52,66,89,57,42,19,37,85,21,8,1,49,64,44,88,16,72,53,45,41,22,
                        75,76,48,83,79,12,25,47,93,46,84,95,82,27,2,39,69,100,24,91,17,6,58,18,32,34,31,3,29,30,11,50,86,5,23,68,61,51,
                        36,33,87,74,43,28,26,9,98,65,20,40,59,56,62,13,10,14,94,60,78,92,54,81,80}, 9
        ));
    }
}
