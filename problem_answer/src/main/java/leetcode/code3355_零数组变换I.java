package leetcode;

import java.util.Arrays;

public class code3355_零数组变换I {

    public static void main(String[] args) {
        System.out.println( new code3355_零数组变换I().isZeroArray(
                new int[]{
                        4,3,2,1
                },
                new int[][]{
                        {1,3},
                        {0,1},
                        {0,2},
                        {0,3}
                }
        ));
    }

    // 堆排序更快
    public boolean isZeroArray2(int[] nums, int[][] queries) {
        int[] step = new int[nums.length+1];
        for (int[] query : queries) {
            step[query[0]]++;
            step[query[1]+1]--;
        }
        for (int a=0, p=0;a<nums.length;a++){
            p += step[a];
            if(p<nums[a]){
                return false;
            }
        }
        return true;
    }

    // 使用排序
    public boolean isZeroArray(int[] nums, int[][] queries) {
        int[] step = new int[nums.length];
        Arrays.sort(queries, (a, b) -> {
            if(a[0]!=b[0]){
                return a[0]-b[0];
            }
            return a[1]-b[1];
        });
        for (int a=0, p=0,i=0,deleteNum=0;a<nums.length;a++){
            while(i<queries.length&&queries[i][0]==a){
                p++;
                step[queries[i][1]]--;
                i++;
            }
            deleteNum = step[a];
            step[a]=p;
            if(step[a]<nums[a]){
                return false;
            }
            p = p+deleteNum;
        }
        return true;
    }


}
