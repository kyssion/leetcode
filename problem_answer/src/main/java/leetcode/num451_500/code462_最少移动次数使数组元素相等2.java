package leetcode.num451_500;

import java.util.Arrays;

public class code462_最少移动次数使数组元素相等2 {

    /**
     * 写麻烦了 , 中位数就可以解决
     * @param args
     */
    public static void main(String[] args) {
        System.out.println(new code462_最少移动次数使数组元素相等2().minMoves2(new int[]{
                203125577,-349566234,230332704,48321315,66379082,386516853,50986744,-250908656,-425653504,-212123143
        }));
    }
    public int minMoves2(int[] nums) {
        if(nums.length==0||nums.length==1){
            return 0;
        }
        Arrays.sort(nums);
        for(int a=1;a<nums.length;a++){
            nums[a] = nums[a]-nums[0];
        }
        nums[0] = 0;
        long all = 0;
        for(int a=1;a<nums.length;a++){
            all+= nums[a];
        }

        long min = Integer.MAX_VALUE;
        long beforeAll = 0;
        for (int a= 0; a<nums.length;a++){
            long after = all - beforeAll - (long)(nums.length-a)*nums[a];
            long bofore = (long)a*nums[a] - beforeAll;
            min = Math.min(after+bofore,min);
            beforeAll += nums[a];
        }
        return (int) min;
    }
}
