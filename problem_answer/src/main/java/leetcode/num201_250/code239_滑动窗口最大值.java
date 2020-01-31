package leetcode.num201_250;

import leetcode.util.ShowUtil;

public class code239_滑动窗口最大值 {

    public static void main(String[] args) {
        int[] arr = new code239_滑动窗口最大值().maxSlidingWindow(new int[] {
                6,8,9,8,7,5,54,3,3,4,5
        }, 3);
        ShowUtil.showArr(arr);
    }

    /**
     * 观察题目意思就能知道 ，  其实我们只要构建一个最大值队列就行了
     * 比如  6,8,9,8,7,5,54,3,3,4,5  k=3 这种情况
     * 第一次 队列是 9,0,0
     * di二次 队列是9,8,0
     * 保持一个递减队列，第一个就是最大值就可以了
     * 使用这种方法就能保证区间最大了
     * @param nums
     * @param k
     * @return
     */
    public int[] maxSlidingWindow(int[] nums, int k) {
        if (k > nums.length) {
            k = nums.length;
        }
        if (k == 0) {
            return new int[nums.length];
        }
        if (k == 1) {
            return nums;
        }
        int[] winNum = new int[k];
        int[] ans = new int[nums.length - k + 1];
        int startIndex = 0;
        int endIndex = 1;
        for (int a = 1; a < k; a++) {
            while (endIndex > startIndex && nums[winNum[endIndex - 1]] < nums[a]) {
                endIndex--;
            }
            winNum[endIndex++] = a;
        }
        int newIndex = 0;
        int index = k;
        while (index < nums.length) {
            int maxIndex = winNum[startIndex % k];
            ans[newIndex++] = nums[maxIndex];
            //超过最大值，弹出第一列
            if (maxIndex == index-k) {
                startIndex++;
            }
            //增加最后一位
            while (endIndex > startIndex && nums[winNum[(endIndex - 1) % k]] < nums[index]) {
                endIndex--;
            }
            winNum[(endIndex) % k] = index;
            endIndex++;
            index++;
        }
        ans[ans.length - 1] = nums[winNum[startIndex % k]];
        return ans;
    }
}
