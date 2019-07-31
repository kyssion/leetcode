package kyssion.leetcode.num351_400;


public class code376_摆动排序 {

    public static void main(String[] args) {
        System.out.println(new code376_摆动排序().wiggleMaxLength(
                new int[]{
                        1,2,3,4,2,3,2,3,2,1,2
                }
        ));
    }

    public int wiggleMaxLength(int[] nums) {
        if (nums.length == 0) {
            return 0;
        }
        //0 由小变大 1 由大变小
        int[][] dp = new int[nums.length][2];
        int[] minSt = new int[nums.length];
        int[] maxSt = new int[nums.length];
        int minIndex = 0;
        int maxIndex = 0;
        for (int a = 0; a < nums.length; a++) {
            while (maxIndex > 0 && nums[maxSt[maxIndex - 1]] <= nums[a]) {
                maxIndex--;
            }
            if (maxIndex != 0) {
                dp[a][0] = dp[maxSt[maxIndex - 1]][1] + 1;
            } else {
                dp[a][0] = 1;
                maxSt[maxIndex++] = a;
            }

            while (minIndex > 0 && nums[minSt[minIndex - 1]] >= nums[a]) {
                minIndex--;
            }
            if (minIndex != 0) {
                dp[a][1] = dp[minSt[minIndex - 1]][0] + 1;
            } else {
                dp[a][1] = 1;
                minSt[minIndex++] = a;
            }

            if (dp[maxSt[maxIndex - 1]][1] < dp[a][1]) {
                maxSt[maxIndex++] = a;
            }
            if (dp[minSt[minIndex - 1]][0] < dp[a][0]) {
                minSt[minIndex++] = a;
            }
        }

        int max = 0;
        for (int[] ints : dp) {
            max = Math.max(Math.max(ints[0], ints[1]), max);
        }
        return max;
    }
}
