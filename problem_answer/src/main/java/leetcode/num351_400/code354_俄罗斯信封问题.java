package leetcode.num351_400;

import java.util.Arrays;
import java.util.Comparator;

public class code354_俄罗斯信封问题 {

    public static void main(String[] args) {
        System.out.println(new code354_俄罗斯信封问题().maxEnvelopes(
                new int[][]{{5,4},{6,4},{6,7},{2,3}}
            )
        );
    }

    public int maxEnvelopes(int[][] envelopes) {
        Arrays.sort(envelopes,(o1,o2)-> o1[0]!=o2[0]?Integer.compare(o1[0],o2[0]):Integer.compare(o1[1],o2[1]));
        int[] dp = new int[envelopes.length];
        int max = 1;
        int allMax = 0;
        for (int a=0;a<envelopes.length;a++){
            max= 1;
            for (int b=0;b<a;b++){
                if(envelopes[b][0]<envelopes[a][0]&&envelopes[b][1]<envelopes[a][1]){
                    max = Math.max(dp[b]+1,max);
                }
            }
            dp[a] = max;
            allMax= Math.max(allMax,dp[a]);
        }
        return allMax;
    }

    /**
     * 有意思利用  h降序 x升序来进行排列
     * @param nums
     * @return
     */
    public int lengthOfLIS(int[] nums) {
        int[] dp = new int[nums.length];
        int len = 0;
        for (int num : nums) {
            int i = Arrays.binarySearch(dp, 0, len, num);
            if (i < 0) {
                i = -(i + 1);
            }
            dp[i] = num;
            if (i == len) {
                len++;
            }
        }
        return len;
    }

    public int maxEnvelopes2(int[][] envelopes) {
        // sort on increasing in first dimension and decreasing in second
        Arrays.sort(envelopes, new Comparator<int[]>() {
                public int compare(int[] arr1, int[] arr2) {
                    if (arr1[0] == arr2[0]) {
                        return arr2[1] - arr1[1];
                    } else {
                        return arr1[0] - arr2[0];
                    }
                }
            }
        );
        // extract the second dimension and run LIS
        int[] secondDim = new int[envelopes.length];
        for (int i = 0; i < envelopes.length; ++i) secondDim[i] = envelopes[i][1];
        return lengthOfLIS(secondDim);
    }

}
