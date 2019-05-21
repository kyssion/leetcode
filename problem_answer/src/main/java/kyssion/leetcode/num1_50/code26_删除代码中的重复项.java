package kyssion.leetcode.num1_50;

/**
 * 给定一个排序数组，你需要在原地删除重复出现的元素，使得每个元素只出现一次，返回移除后数组的新长度。
 *
 * 不要使用额外的数组空间，你必须在原地修改输入数组并在使用 O(1) 额外空间的条件下完成。
 *
 * 示例 1:
 *
 * 给定数组 nums = [1,1,2],
 *
 * 函数应该返回新的长度 2, 并且原数组 nums 的前两个元素被修改为 1, 2。
 *
 * 你不需要考虑数组中超出新长度后面的元素。
 * 示例 2:
 *
 * 给定 nums = [0,0,1,1,1,2,2,3,3,4],
 *
 * 函数应该返回新的长度 5, 并且原数组 nums 的前五个元素被修改为 0, 1, 2, 3, 4。
 *
 * 你不需要考虑数组中超出新长度后面的元素。
 * 说明:
 *
 * 为什么返回数值是整数，但输出的答案是数组呢?
 *
 * 请注意，输入数组是以“引用”方式传递的，这意味着在函数里修改输入数组对于调用者是可见的。
 *
 * 你可以想象内部操作如下:
 *
 * // nums 是以“引用”方式传递的。也就是说，不对实参做任何拷贝
 * int len = removeDuplicates(nums);
 *
 * // 在函数里修改输入数组对于调用者是可见的。
 * // 根据你的函数返回的长度, 它会打印出数组中该长度范围内的所有元素。
 * for (int i = 0; i < len; i++) {
 *     print(nums[i]);
 * }
 */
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
