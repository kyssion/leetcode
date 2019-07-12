package kyssion.leetcode.num251_300;

public class code268_缺失的数字 {
    public static void main(String[] args) {
        System.out.println(new code268_缺失的数字().missingNumber(
                new int[]{
                       0,1
                }
        ));
    }

    /**
     * 数字迭代法
     * @param nums
     * @return
     */
    public int missingNumber(int[] nums) {
        int index = 0;
        while (index < nums.length) {
            if (nums[index] != index) {
                if(nums[index]==nums.length){
                    index++;
                    continue;
                }
                int next = nums[nums[index]];
                nums[nums[index]] = nums[index];
                nums[index] = next;
            } else {
                index++;
            }
        }
        for (int a = 0; a < nums.length; a++) {
            if(nums[a]!=a){
                return a;
            }
        }
        return nums.length;
    }

    /**
     * 数学法一步到位
     * @param nums
     * @return
     */
    public int missingNumber2(int[] nums) {
        int sum=0,len=nums.length;
        for (int i = 0; i <len; i++) {
            sum+=nums[i];
        }
        return len*(len+1)/2-sum;
    }
}
