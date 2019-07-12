package kyssion.leetcode.num251_300;

public class code260_只出现一次的数字3 {
    /**
     * 二进制玄学,以后研究
     * @param nums
     * @return
     */
    public int[] singleNumber(int[] nums) {
        int diff = 0;
        int [] res = new int[2];
        for (int num : nums) diff ^= num;

        diff &= -diff;//-diff先取补码，再加一，此句找出最右侧的1

        for (int num : nums){
            if ((num & diff) == 0) res[0] ^= num;
            else res[1] ^= num;
        }
        return res;
    }
}
