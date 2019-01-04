package kyssion.leetcode;

/**
 * 给定两个大小为 m 和 n 的有序数组 nums1 和 nums2。
 * <p>
 * 请你找出这两个有序数组的中位数，并且要求算法的时间复杂度为 O(log(m + n))。
 * <p>
 * 你可以假设 nums1 和 nums2 不会同时为空。
 * <p>
 * 示例 1:
 * <p>
 * nums1 = [1, 3]
 * nums2 = [2]
 * <p>
 * 则中位数是 2.0
 * 示例 2:
 * <p>
 * nums1 = [1, 2]
 * nums2 = [3, 4]
 * <p>
 * 则中位数是 (2 + 3)/2 = 2.5
 */
public class code4_寻找两个有序数组的中位数 {
    public static void main(String[] args) {
        System.out.println(new code4_寻找两个有序数组的中位数().findMedianSortedArrays(
                new int[]{1, 2}, new int[]{3, 4}
        ));
    }

    /**
     * 解法二 注意中位数的特性, 进行假设 生成数组A,B,划分成如下的部分
     * 想比较前面的方法特殊使用了中位这个概念
     * 将 text{left_A}left_A 和 text{left_B}left_B 放入一个集合，并将 text{right_A}right_A 和 text{right\_B}right_B 放入另一个集合。 再把这两个新的集合分别命名为 \text{left\_part}left_part 和 \text{right\_part}right_part：
     * <p>
     * left_part          |        right_part
     * A[0], A[1], ..., A[i-1]  |  A[i], A[i+1], ..., A[m-1]
     * B[0], B[1], ..., B[j-1]  |  B[j], B[j+1], ..., B[n-1]
     * 此时中位数就是
     * max(A[i−1],B[j−1]), 当 m + nm+n 为奇数时
     * (max(A[i−1],B[j−1])+min(A[i],B[j]))/2  当 m + nm+n 为偶数时
     * <p>
     * 这题很巧妙--> 假设a的中间就是中位数,那么b 对应的位置
     *
     * @param nums1
     * @param nums2
     * @return
     */
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        if (nums2.length > nums1.length) {
            int[] i = nums1;
            nums1 = nums2;
            nums2 = i;
        }
        int needIndex = (nums1.length + nums2.length) / 2;
        int start = 0;
        int end = needIndex;
        int index1 = needIndex;
        int index2 = 0;
        while (true) {
            if (isOk(nums1, nums2, index1, index2)) {
                break;
            } else {
                if (nums1[index1] > nums2[index2 + 1]) {
                    end = (start + end) / 2;
                }else if (nums1[index1] < nums2[index2]) {
                    start = (start + end) / 2;
                }
            }
            needIndex = 123;
        }
        return 123;
    }

    public boolean isOk(int[] nums1, int[] nums2, int index1, int index2) {
        return true;
    }
}
