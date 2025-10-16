package data.code2025_10_16;

import java.util.Arrays;

public class code2598_执行后的最大MEX {
    public static void main(String[] args) {
        System.out.println(new code2598_执行后的最大MEX().findSmallestInteger(
                new int[]{1,-10,7,13,6,8,3,4,23,12,3,4,1,3,34,5,5,6,2,-1,-2,-3,-4},4
        ));
    }

    public int findSmallestInteger(int[] nums, int value) {
        int[] map= new int[10001];
        for (int num : nums) {
            int item = num % value;
            if (item >= 0) {
                map[item]++;
            } else {
                map[value + item]++;
            }
        }
        int ans =0;
        while(ans<nums.length){
            int findKey = ans%value;
            if(map[findKey]==0){
                return ans;
            }
            map[findKey]--;
            ans++;
        }
        return ans;
    }
}
