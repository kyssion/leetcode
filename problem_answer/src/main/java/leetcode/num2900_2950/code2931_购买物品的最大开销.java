package leetcode.num2900_2950;

import java.util.Arrays;

public class code2931_购买物品的最大开销 {
    public static void main(String[] args) {
        System.out.println(new code2931_购买物品的最大开销().maxSpending(
                new int[][]{
                        {8,5,2},
                        {6,4,1},
                        {9,7,3}
                }
        ));
    }
    public long maxSpending(int[][] values) {
        if(values.length==0){
            return 0;
        }
        int[] item = new int[values.length*values[0].length];
        int length = 0;
        for(int i=0;i<values.length;i++){
            for(int j=0;j<values[i].length;j++){
                item[length++] = values[i][j];
            }
        }
        Arrays.sort(item);
        long ans = 0;
        for(int a=0;a<item.length;a++){
            ans += (long) item[a] *(a+1);
        }
        return ans;
    }
}
