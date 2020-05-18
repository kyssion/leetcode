package code_test;



public class leetcode {

    public static void main(String[] args) {
        System.out.println( new leetcode().findMaxAverage(
                new int[]{
                        1,12,-5,-6,50,3
                },4
        ));
    }

    public double findMaxAverage(int[] nums, int k){
        double all = 0;
        for (int a=0;a<k;a++){
            all+= nums[a];
        }
        double six = all/k;
        for (int a=k;a<nums.length;a++){
            double now = all - nums[a-k]+nums[a];
            six = Math.max(six,now/k);
            all = now;
        }
        return six;
    }

    public int maxProduct(int[] nums) {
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
}
