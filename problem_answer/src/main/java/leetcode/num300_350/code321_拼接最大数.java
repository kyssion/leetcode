package leetcode.num300_350;

import leetcode.util.ShowUtil;

public class code321_拼接最大数 {
    public static void main(String[] args) {
        int[] ans = new code321_拼接最大数().maxNumber(
                new int[]{
                        9, 1, 2, 5, 8, 3
                }, new int[]{
                        3, 4, 6, 5, 3, 8, 9, 8, 6, 5, 4, 3, 2
                }, 5
        );
        ShowUtil.showArr(ans);
    }

    public int[] maxNumber(int[] nums1, int[] nums2, int k) {
        int[] ans = new int[k];
        for (int a = 0; a <= nums1.length && a <= k; a++) {
            if (k - a > nums2.length) {
                continue;
            }
            int[] now = merge(getMaxArr(nums1, a), getMaxArr(nums2, k - a));
            for (int index = 0; index < now.length; index++) {
                if (now[index] > ans[index]) {
                    ans = now;
                    break;
                } else if (now[index] < ans[index]) {
                    break;
                }
            }
        }
        return ans;
    }

    private int[] merge(int[] maxArr, int[] maxArr1) {
        int[] merge = new int[maxArr.length + maxArr1.length];
        int a = 0;
        int b = 0;
        int index = 0;
        while (a < maxArr.length && b < maxArr1.length) {
            if (maxArr[a] >= maxArr1[b]) {
                merge[index++] = maxArr[a++];
            } else {
                merge[index++] = maxArr1[b++];
            }
        }
        if (a != maxArr.length) {
            while (a < maxArr.length) {
                merge[index++] = maxArr[a++];
            }
        }
        if (b != maxArr1.length) {
            while (b < maxArr1.length) {
                merge[index++] = maxArr1[b++];
            }
        }
        return merge;
    }

    private int[] getMaxArr(int[] nums, int a) {
        if (a == 0) {
            return new int[0];
        }
        int[] ans = new int[a];
        int index = 0;
        for (int i = 0; i < nums.length; i++) {
            while (index > 0 && ans[index - 1] < nums[i]) {
                if (a - index <= nums.length - i - 1) {
                    index--;
                } else {
                    break;
                }
            }
            if (index < ans.length) {
                ans[index++] = nums[i];
            }
        }
        return ans;
    }
}