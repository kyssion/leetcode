package leetcode.num151_200;

import java.util.Arrays;

public class code169_求众数 {
    public static void main(String[] args) {

    }

    int midle = 0;

    public int majorityElement(int[] nums) {
        if (nums.length == 0) {
            return nums[0];
        }
        Arrays.sort(nums);
        return nums[nums.length/2+1];
    }

    /**
     * 巧妙写法 -- 动态规划的思想 --
     * 想想一下如果存在一个这种的数会是什么情况呢?
     * 最坏的情况一定是这种的 x x p x p
     * 所以如果是x就+1 不是不是就-1 那么第二代道最后大于0 的一定是 众数
     * 类似鹏鹏消除方法
     * @param nums
     * @return
     */
    public int majorityElement2(int[] nums) {
        int count=0;//计算当前的数字出现的次数
        int mj=0;// 当前判断的元素
        for (int i = 0; i < nums.length; i++) {
            if(count==0){//当次数为0时，则换下一判断元素
                mj=nums[i];
                count=1;
            } else if (nums[i]==mj) {
                count++;//当前元素等于判断元素，次数加一
            } else {
                count--;//不等于则次数减一
            }
        }
        return mj;
    }
}
