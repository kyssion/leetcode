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
     * 类似鹏鹏消除方法
     * 想到这个解法的思维 ， 如果是先简单化问题 ， 如果只有两个数据的时候怎么处理 ，
     * 然后扩展到其他场景 ， 多个的情况下怎么处理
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

    public void rotate(int[] nums, int k) {
        int[] ans = new int[k];
        for (int a=nums.length-k,b=0;a<nums.length;a++,b++){
            ans[b] = nums[a];
        }
        for (int a= nums.length-k-1,b=nums.length-1;a>=0;a--,b--){
            nums[b] = nums[a];
        }
        System.arraycopy(ans, 0, nums, 0, k);
    }
}
