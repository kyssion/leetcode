package leetcode;

import java.text.SimpleDateFormat;
import java.util.Arrays;

public class code2176_统计数组中相等且可以被整除的数对 {
    public static void main(String[] args) {
        System.out.println(new code2176_统计数组中相等且可以被整除的数对().countPairs(new int[]{3,1,2,2,2,1,3}, 2));
    }
    public int countPairs(int[] nums, int k) {
        int ans = 0;
        for (int i = 0; i < nums.length; i++){
            for (int j = i + 1; j < nums.length; j++){
                if (nums[i] == nums[j] && nums[i] % k == 0){
                    ans++;
                }
            }
        }
        return ans;
    }
    public int countPairsV2(int[] nums, int k) {
        int n = nums.length, res = 0;
        // 存储nums[i]最近的nums[j]的下标，只是最新值
        int[] arr = new int[101];
        // 存储nums[i]对应的下一个nums[j]的下标 //todo 这个小技巧挺有意思的. 这个东西是一个前缀
        int[] rec = new int[n];
        Arrays.fill(arr, -1);
        for (int i = n - 1; i >= 0; i--) {
            rec[i] = arr[nums[i]];
            arr[nums[i]] = i;
        }
        for (int i = 0; i < n - 1; i++) {
            // 不需要逐个遍历，只看相同的数
            int j = rec[i];
            while (j > -1) {
                if (i * j % k == 0) {
                    res++;
                }
                j = rec[j];
            }
        }
        return res;
    }
}
