package leetcode.num451_500;

import java.util.Arrays;

public class code453_最小移动次数使数组元素相等 {
    /**
     * 化0为整的一种思维 所有的数字都+1 其实等价于其中给一个数字减一
     * @param nums
     * @return
     */
    public int minMoves(int[] nums) {
        if(nums==null||nums.length<=0)
            return 0;
        int min=Integer.MAX_VALUE;
        for(int i=0;i<nums.length;i++){
            min=min<nums[i]?min:nums[i];
        }
        int res=0;
        for(int i=0;i<nums.length;i++){
            res+=(nums[i]-min);
        }
        return res;
    }
}
