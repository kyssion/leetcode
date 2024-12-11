package leetcode.num251_300;

public class code280_摆动排序 {
    public static void main(String[] args) {
        new code280_摆动排序().wiggleSort(
                new int[]{3,5,2,1,6,4}
        );
    }
    public void wiggleSort(int[] nums) {
        int left =0; int right =1;
        while(right< nums.length){
            if (left%2==0){
                if (nums[left]>nums[right]){
                    int a= nums[left];
                    nums[left]= nums[right];
                    nums[right]= a;
                }
            }else{
                if (nums[left]<nums[right]){
                    int a= nums[left];
                    nums[left]= nums[right];
                    nums[right]= a;
                }
            }
            left++;
            right++;
        }
    }
}
