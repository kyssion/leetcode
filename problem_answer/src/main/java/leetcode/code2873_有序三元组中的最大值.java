package leetcode;

public class code2873_有序三元组中的最大值 {

    public static void main(String[] args) {
        System.out.println(new code2873_有序三元组中的最大值().maximumTripletValue(
                new int[]{
                        10,13,6,2         }
        ));
    }

    // todo 看看就好了 , 主义一些优化思路, 其实有些中间变量可以合并
    public long maximumTripletValueV2(int[] nums) {
        int n = nums.length;
        long res = 0;
        long imax = 0;
        long dmax = 0;
        for(int k = 0; k < n; k++){
            res = Math.max(res, dmax * nums[k]);
            dmax = Math.max(dmax, imax - nums[k]);
            imax = Math.max(imax, nums[k]);
        }
        return res;
    }

    public long maximumTripletValue(int[] nums) {
        long ans = 0;int index = 1,nextMax = 0,sub =0;
        while(index<nums.length-1){
            if(nums[index-1]>nums[index]){
                nextMax = nums[index-1];
                sub = nums[index-1] - nums[index];
                index++;
                break;
            }
            index++;
        }
        while(index<nums.length){
            ans = Math.max(ans, (sub)*(long)nums[index]);
            if(nums[index]> nextMax){
                nextMax = nums[index];
            } else {
                if(nextMax-nums[index]>sub){
                    sub = nextMax-nums[index];
                }
            }
            index++;
        }
        return ans;
    }
}

