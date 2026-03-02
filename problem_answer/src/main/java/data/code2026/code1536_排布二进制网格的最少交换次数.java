package data.code2026;

import java.util.Arrays;

public class code1536_排布二进制网格的最少交换次数 {
    public static void main(String[] args) {
        System.out.println(new code1536_排布二进制网格的最少交换次数().minSwaps(
                new int[][]{
                        {0,0,1},
                        {1,1,0},
                        {1,0,0}
                }
        ));
    }
    public int minSwaps(int[][] grid) {
        // 剩余的数字 -> 位置
        int[] nums = new int[grid.length];
        for(int i =0;i<grid.length;i++){
            int num = 0;
            for(int j = grid[0].length-1;j>=0;j--){
                if(grid[i][j]==0){
                    num++;
                }else{
                    break;
                }
            }
            nums[i] = num;
        }
        // 模拟冒泡排序 n-1;
        int step=0;
        for(int i = nums.length-1,j=0;i>=1;i--,j++){
            int findIndex = -1;
            for(int p = j;p<nums.length;p++){
                if(nums[p]>=i){
                    findIndex = p;
                    break;
                }
            }
            if(findIndex==-1){
                return -1;
            }
            for(int p = findIndex;p>j;p--){
                int item = nums[p-1];
                nums[p-1] = nums[p];
                nums[p] = item;
                step++;
            }
        }
        return step;
    }
}
