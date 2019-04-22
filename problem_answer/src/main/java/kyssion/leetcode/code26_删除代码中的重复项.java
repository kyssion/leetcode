package kyssion.leetcode;

public class code26_删除代码中的重复项 {
    public static void main(String[] args) {
        int[] i = new int[]{
                1, 1,2
        };
        int item = new code26_删除代码中的重复项().removeDuplicates(i);
        for (int a=0;a<i.length-item;a++){
            System.out.print(i[a]+" ");
        }
    }

    /**
     * 常规思路,简单点说,就是向后搜索所有相似的数据,然后超前搜索相关的数据
     * @param nums
     * @return
     */
    public int removeDuplicates(int[] nums) {
        int allStep = 0;
        int n = nums.length;
        for (int step = 0, a = 0; a < n - allStep; ) {
            if(a+step==n-allStep){
                allStep+=step-1;
                break;
            }
            if (step != 0 && nums[a + step] == nums[a]) {
                step++;
                continue;
            }
            if ((step != 0 && nums[a + step] != nums[a])) {
                //这里只需要遍历到n-allStep的位置就行了,因为这个点的时候最后allstep个数据已经无效了
                for (int b = a + step; b < n - allStep; b++) {
                    nums[b - step + 1] = nums[b];
                }
                a++;
                allStep += step - 1;
                step = 0;
                continue;
            }

            step++;
        }
        return n-allStep;
    }

    /**
     * 方法2 只要知道之前的重复的位置的化,只需要将第a-befoeIndex位置的数据设置成nums[a]的即可
     * @param nums
     * @return
     */
    public int removeDuplicates2(int[] nums) {
        int beforeIndex = 0;
        for (int a = 1; a < nums.length; a++) {
            if (nums[a] == nums[a - 1]) {
                beforeIndex++;
                continue;
            }
            nums[a - beforeIndex] = nums[a];
        }
        return nums.length-beforeIndex;
    }
}
