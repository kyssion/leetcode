package leetcode.num951_1000;

import java.util.Arrays;
import java.util.WeakHashMap;

public class code976_三角形的最大周长 {
    // todo 这里比较神奇 - 可以在排序的过程中就处理掉
    public int largestPerimeter(int[] nums) {
        int n = nums.length;
        // 排序，最大值放在最前面，最大值天然满足三个条件中的两个条件
        for(int i = 0; i < n ; i++){
            for(int j = i + 1; j < n; j++){
                if(nums[i] < nums[j]){
                    int temp = nums[i];
                    nums[i] = nums[j];
                    nums[j] = temp;
                }
            }
            // 如果已经找到三个最大值，判断第三个条件是否成立
            if(i>=2 && nums[i] + nums[i - 1] > nums[i - 2]){
                return nums[i] + nums[i - 1]+nums[i - 2];
            }
        }
        return 0;
    }
    public int largestPerimeterV2(int[] nums) {
        Arrays.sort(nums);
        for(int i = nums.length-1;i>=2;i--){
            if(nums[i]<nums[i-1]+nums[i-2]){
                return nums[i]+nums[i-1]+nums[i-2];
            }
        }
        return 0;
    }

    public static void main(String[] args) {
        System.out.println(new code976_三角形的最大周长().maxBottlesDrunk(
                10,3
        ));
    }
    public int maxBottlesDrunk(int numBottles, int numExchange) {
        int ans = numBottles;
        int shenNum = numBottles;
        while(shenNum>=numExchange){
            ans++;
            shenNum = shenNum-numExchange+1;
            numExchange++;
        }
        return ans;
    }
}
