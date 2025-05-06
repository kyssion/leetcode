package leetcode;

public class code1920_基于排列构建数组 {
    public static void main(String[] args) {
        System.out.println(new code1920_基于排列构建数组().buildArray(
                new int[]{
                        0,2,1,5,3,4
                }
        ));
    }

    public int[] buildArrayV2(int[] nums){
        for (int a = 0; a < nums.length; a++){
            nums[a] = nums[a]+(nums[nums[a]]%1000)*1000;
        }
        for(int a=0;a<nums.length;a++){
            nums[a] = nums[a]/1000;
        }
        return nums;
    }

    public  int[] buildArray(int[] nums){
        int[] ans = new int[nums.length];
        for (int a = 0; a < nums.length; a++){
            ans[a] = nums[nums[a]];
        }
        return ans;
    }

    public int[] buildArrayOther(int[] nums) {
        int INT = nums.length;
        for(int a=0;a<nums.length;a++){
            if(nums[a]>=INT){
                continue;
            }
            int index = a;
            int temp = nums[index];
            while(nums[index]<INT&&nums[nums[index]]<INT){
                int nextIndex = nums[index];
                nums[index] = nums[nums[index]]+INT;
                index = nextIndex;
            }
            nums[index] = temp+INT;
        }
        for (int a=0;a<nums.length;a++){
            nums[a] = nums[a]-INT;
        }
        return nums;
    }
}
