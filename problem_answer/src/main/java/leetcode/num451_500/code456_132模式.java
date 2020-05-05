package leetcode.num451_500;

public class code456_132模式 {

    public static void main(String[] args) {
        System.out.println(new code456_132模式().find132pattern(
                new int[]{
                        -2,1,2,-2,1,2
                }
        ));
    }

    public boolean find132pattern(int[] nums) {
        int[] max = new int[nums.length];
        int[] min = new int[nums.length];
        int l = 0;
        max[l] = nums[0];
        min[l] = nums[0];
        l++;
        for(int a=1;a<nums.length;a++){
            if(nums[a]>min[l-1]&&nums[a]<max[l-1]){
                return true;
            }
            if(nums[a]<=min[l-1]){
                max[l] = nums[a];
                min[l] = nums[a];
                l++;
            }else{
                max[l-1] = nums[a];
                while(l>1){
                    if(max[l-1]>min[l-2]&&max[l-1]<max[l-2]){
                        return true;
                    }
                    if(max[l-1]<=min[l-2]){
                        break;
                    }
                    max[l-2] = max[l-1];
                    min[l-2] = min[l-1];
                    l--;
                }
            }
        }
        return false;
    }
}
