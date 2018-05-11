package leetcode;

/**
 * 两个排序数组的中位数
 * <p>
 * 给定两个大小为 m 和 n 的有序数组 nums1 和 nums2 。
 * <p>
 * 请找出这两个有序数组的中位数。要求算法的时间复杂度为 O(log (m+n)) 。
 * <p>
 * 示例 1:
 * <p>
 * nums1 = [1, 3]
 * nums2 = [2]
 * <p>
 * 中位数是 2.0
 * 示例 2:
 * <p>
 * nums1 = [1, 2]
 * nums2 = [3, 4]
 * <p>
 * 中位数是 (2 + 3)/2 = 2.5
 */
public class Code04 {
    public static void main(String[] args) {
        System.out.println(new Code04().findMedianSortedArrays(
                new int[]{2}, new int[]{1, 3}
        ));
    }

    /**
     * 我的做法很简单的 二分查找扩展，基于位置而不是值
     * @param nums1
     * @param nums2
     * @return
     */
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        if (nums1.length == 0) {
            return getzhong(nums2);
        }
        if (nums2.length == 0) {
            return getzhong(nums1);
        }
        if (nums1.length == 1 && nums2.length == 1) {
            return ((double) nums1[0] + (double) nums2[0]) / 2.0;
        }
        int index = 0;
        int end = 2;
        int[][] need = new int[][]{
                {(nums1.length + nums2.length) / 2 + 1, -1},
                {(nums1.length + nums2.length) % 2 == 0 ?
                        (nums1.length + nums2.length) / 2 :
                        (nums1.length + nums2.length) / 2 + 1, -1}
        };
        while (index < end) {
            int ns1 = 0, ne1 = nums1.length - 1;
            int ns2 = 0, ne2 = nums2.length - 1;
            while (true) {
                int needone = nums1[(ns1 + ne1) / 2];
                int needtwo = nums2[(ns2 + ne2) / 2];
                int indexone = getAllIndex(nums2, (ns1 + ne1) / 2, needone, ns2, ne2, 1);
                int indextwo = getAllIndex(nums1, (ns2 + ne2) / 2, needtwo, ns1, ne1, 2);
                if (indexone > need[index][0]) {
                    ne1 = ((ns1 + ne1) / 2 - 1) < ns1 ? ns1 : (ns1 + ne1) / 2 - 1;
                } else if (indexone < need[index][0]) {
                    ns1 = ((ns1 + ne1) / 2 + 1) > ne1 ? ne1 : (ns1 + ne1) / 2 + 1;
                } else {
                    need[index][1] = needone;
                    break;
                }
                if (indextwo > need[index][0]) {
                    ne2 = ((ns2 + ne2) / 2 - 1) < ns2 ? ns2 : (ns2 + ne2) / 2 - 1;
                } else if (indextwo < need[index][0]) {
                    ns2 = ((ns2 + ne2) / 2 + 1) > ne2 ? ne2 : (ns2 + ne2) / 2 + 1;
                } else {
                    need[index][1] = needtwo;
                    break;
                }
            }
            index++;
        }
        return ((double) need[0][1] + (double) need[1][1]) / 2;
    }

    private double getzhong(int[] nums1) {
        if (nums1.length % 2 == 0) {
            return ((double) nums1[(nums1.length / 2 - 1)] + (double) nums1[(nums1.length / 2)]) / 2.0;
        } else {
            return nums1[nums1.length / 2];
        }
    }

    public int getAllIndex(int[] n, int before, int item, int start, int end, int type) {
        while (start < end) {
            if (type == 1) {
                if (item > n[(start + end) / 2]) {
                    start = (start + end) / 2 + 1;
                } else {
                    end = (start + end) / 2 - 1;
                }
            }else{
                if (item >= n[(start + end) / 2]) {
                    start = (start + end) / 2 + 1;
                } else {
                    end = (start + end) / 2 - 1;
                }
            }
        }
        if (n[start] < item) {
            return before + start + 2;
        } else {
            return before + start + 1;
        }
    }
}
