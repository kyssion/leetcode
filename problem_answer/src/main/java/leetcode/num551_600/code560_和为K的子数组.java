package leetcode.num551_600;

public class code560_和为K的子数组 {
    public int subarraySum(int[] nums, int k) {
        if(nums.length==0){
            return 0;
        }
        int[] beforeNm = new int[nums.length];
        int all = 0;
        beforeNm[0] = nums[0];
        for(int a=1;a<beforeNm.length;a++){
            beforeNm[a] = nums[a]+beforeNm[a-1];
        }

        return 0;
    }
}
