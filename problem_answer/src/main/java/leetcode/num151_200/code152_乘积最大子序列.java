package leetcode.num151_200;

public class code152_乘积最大子序列 {
    public static void main(String[] args) {
        System.out.println(new code152_乘积最大子序列().maxProduct(
                new int[]{
                        2,3,-2,4,3,4,5,4,-18,-3,2,-2,-1,2,-3,4,-3,2
                }
        ));
    }

    /**
     * 注意一个点,就是可能会发生负数乘负数导致结果有问题
     * @param nums
     * @return
     */
    public int maxProduct(int[] nums) {
        if (nums == null || nums.length == 0) {
            return 0;
        }
        int[] other = new int[nums.length];
        int max = nums[0];
        if (nums[0] < 0) {
            other[0] = nums[0];
            nums[0] = 0;
        }
        for (int a = 1; a < nums.length; a++) {
            if (nums[a] > 0) {
                other[a] = Math.min(0, nums[a] * other[a - 1]);
                nums[a] = Math.max(nums[a], nums[a - 1] * nums[a]);
            } else {
                other[a] = Math.min(nums[a], nums[a - 1] * nums[a]);
                nums[a] = Math.max(0, other[a - 1] * nums[a]);
            }
            max = Math.max(nums[a], max);
        }
        return max;
    }


    /**
     * 当前最大值 等于之前位置为正数或者负数的最大值
     * @param nums
     * @return
     */
    public int maxProduct2(int[] nums) {
        int max=Integer.MIN_VALUE,imin=1,imax=1;
        for(int i=0;i<nums.length;i++){
            if(nums[i]<0){
                int temp=imax;
                imax=imin;
                imin=temp;
            }
            imax=Math.max(nums[i]*imax,nums[i]);
            imin=Math.min(nums[i]*imin,nums[i]);
            max=Math.max(imax,max);
        }
        return max;
    }

    public int maxProduct3(int[] nums) {
        int maxMin = Integer.MIN_VALUE;
        int max = nums[0];
        int all = 1;
        boolean isFirst = false;
        for (int a=0;a<nums.length;a++){
            all = all* nums[a];
            if(nums[a]==0){
                max = Math.max(0,max);
                all = 1;
                maxMin = Integer.MIN_VALUE;
                isFirst = false;
            }else{
                if(nums[a]<0&&!isFirst){
                    maxMin = all;
                    isFirst = true;
                    continue;
                }
                if(all>0){
                    max = Math.max(all,max);
                }else{
                    max = Math.max(all/maxMin,max);
                }
            }
        }
        return max;
    }

}
