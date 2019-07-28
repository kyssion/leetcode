package kyssion.leetcode.num300_350;

public class code334_递增的三元子序列 {

    public static void main(String[] args) {
        System.out.println(new code334_递增的三元子序列().increasingTriplet(
                new int[]{
                        1, 2, -6, 6
                }
        ));
        System.out.println(new code334_递增的三元子序列().increasingTriplet2(
                new int[]{
                        1,3,1,2
                }
        ));
    }

    public boolean increasingTriplet(int[] nums) {
        if (nums.length <= 2) {
            return false;
        }
        int minOne = Integer.MIN_VALUE;
        int minTwo = Integer.MAX_VALUE;
        int tryMin = Integer.MAX_VALUE;
        for (int a = 0; a < nums.length; a++) {
            if (nums[a] > minTwo && minOne != Integer.MIN_VALUE) {
                return true;
            }
            if (nums[a] > minTwo) {
                if (minOne == Integer.MIN_VALUE) {
                    minOne = minTwo;
                    minTwo = nums[a];
                }
            } else if (nums[a] > minOne && nums[a] < minTwo) {
                if (tryMin != Integer.MAX_VALUE) {
                    minOne = tryMin;
                    minTwo = nums[a];
                    tryMin = Integer.MAX_VALUE;
                } else {
                    minTwo = nums[a];
                }
            } else if (nums[a] < minOne) {
                if (nums[a] <= tryMin) {
                    tryMin = nums[a];
                } else {
                    minOne = tryMin;
                    minTwo = nums[a];
                    tryMin = Integer.MAX_VALUE;
                }
            }
        }
        return false;
    }

    /**
     * 这个思路其实一开始也想到了,但是后来否定了
     * 因为我认为如果来了一个新的最小值那么和现在的最大值的顺序是有问题的
     * 其实没有必要这样考虑
     * 做算法一定要考虑变量的状态问题,
     * 最小值在进行更新的时候其实并不影响如果一个数比最大值还要大的时候其实之前的状态已经决定的最大值之前必须有一个最小值
     * 我们需要思考变量变化的状态而不是变量当前的状态
     * @param nums
     * @return
     */
    public boolean increasingTriplet2(int[] nums) {
        int length = nums.length;
        if (length < 3)
            return false;
        int large_val, small_val;
        large_val = small_val = Integer.MAX_VALUE;
        for (int i = 0; i < length; i++)
            if (nums[i] <= small_val)
                small_val = nums[i];
            else if (nums[i] <= large_val)
                large_val = nums[i];
            else
                return true;
        return false;
    }
}
