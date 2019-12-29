package leetcode.num151_200;

public class code189_旋转数组 {

    public static void main(String[] args) {
        int[] arrs = new int[] {
                1,2,3,4,5,6,7
        };
        new code189_旋转数组().rotate(arrs, 12312);
        for (int a: arrs){
            System.out.print(a+" ");
        }
        System.out.println();
    }

    public void rotate(int[] nums, int k) {
        int length = nums.length;
        if(k==0||length==0){
            return;
        }
        k = (k % length);
        resert(nums,0,length-1);
        resert(nums,0,k-1);
        resert(nums,k,length-1);
    }

    public void resert(int[] nums, int start, int end) {
        while (start <= end) {
            int a = nums[start];
            nums[start] = nums[end];
            nums[end] = a;
            start++;
            end--;
        }
    }
}
