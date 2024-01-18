package leetcode.num2001_2500;

import java.util.Arrays;

public class code2171_拿出数目最少的魔法豆 {
    public static void main(String[] args) {
        System.out.println( new code2171_拿出数目最少的魔法豆().minimumRemoval(
                new int[]{2,10,3,2}
        ));
    }

    public long minimumRemovalV2(int[] beans) {
        long sum = 0;
        int[] number = new int[100001];
        for (int bean : beans) {
            number[bean]++;
            sum += bean;
        }
        int length = beans.length;
        long ans = 0;
        for (int i = 1; i < 100001; i++) {
            if (number[i] > 0) {
                ans = Math.max(ans, (long) length * i);
                length -= number[i];
            }
        }
        return sum - ans;
    }

    public long minimumRemoval(int[] beans){
        long minBefore = 0;
        int beforeBase = beans[0];
        for (int a=1;a<beans.length;a++){
            if(beans[a]<=beforeBase){
                minBefore= minBefore+beans[a]<beforeBase? beans[a]:beforeBase;
            }else{
                // 这里使用优先队列处理 -> 遍历所有大于前面基准的豆子数 , 选一个和最小的, 然后更新minBefore , 然后更新队列吧小于新的基准的都出列 .
            }
        }
        return minBefore;
    }
    
    
    // 排序思路 : 最普通的能想到的.
    public long minimumRemovalV1(int[] beans) {
        Arrays.sort(beans);
        long all = 0;
        for (long bean : beans) {
            all += bean;
        }
        // 16 - 4* (4-1)
        long minSun = Long.MAX_VALUE;
        for (int a=0;a< beans.length;a++){
            minSun = Math.min(all- ((long) (beans[a]) *(beans.length-a)),minSun);
        }
        return minSun;
    }
}
