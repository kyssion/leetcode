package leetcode.num300_350;

import leetcode.util.ShowUtil;

public class code321_拼接最大数 {
    /**
     * [2,5,6,4,4,0]
     * [7,3,8,0,6,5,7,6,2]
     * 15
     * @param args
     */
    public static void main(String[] args) {
        int[] ans = new code321_拼接最大数().maxNumber(
                new int[] {
                        2,5,6,4,4,0
                }, new int[] {
                        7,3,8,0,6,5,7,6,2
                }, 15
        );
        ShowUtil.showArr(ans);
    }

    /**
     * 有问题
     * @param nums1
     * @param nums2
     * @param k
     * @return
     */
    public int[] maxNumber(int[] nums1, int[] nums2, int k) {
        int all = nums1.length + nums2.length;
        int[] ans = new int[k];
        int length = 0;
        int nums1Index = 0;
        int nums2Index = 0;
        while (length < k && nums1Index < nums1.length && nums2Index < nums2.length) {
            int maxNum;
            if (nums1[nums1Index] > nums2[nums2Index]) {
                maxNum = nums1[nums1Index];
                nums1Index++;
            } else {
                maxNum = nums2[nums2Index];
                nums2Index++;
            }
            int download = all - nums1Index - nums2Index;
            while (length > 0 && download > k - length - 1 && ans[length - 1] < maxNum) {
                length--;
            }
            ans[length++] = maxNum;
        }
        while (length<k&&nums1Index < nums1.length) {
            ans[length++] = nums1[nums1Index++];
        }
        while (length<k&&nums2Index < nums2.length) {
            ans[length++] = nums2[nums2Index++];
        }
        return ans;
    }
}