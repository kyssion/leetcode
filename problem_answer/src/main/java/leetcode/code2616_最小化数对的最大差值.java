package leetcode;

import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Set;

public class code2616_最小化数对的最大差值 {
    public static void main(String[] args) {
        System.out.println(new code2616_最小化数对的最大差值().minimizeMax(
                new int[]{1,2},
                1
        ));
    }

    // 二分找答案
    public int minimizeMax(int[] nums, int p) {
        if(nums.length == 1) return 0;
        int left = 0;
        int right = 100000000;
        Arrays.sort(nums);
        while(left<right){
            int m = (left+right)/2;
            if(tryM(m,nums,p)){
                right = m;
            }else{
                left = m+1;
            }
        }
        return left;
    }

    private boolean tryM(int m, int[] nums, int p) {
        int num = 0;
        for(int i=1;i<nums.length;i++){
            if(nums[i]-nums[i-1]<=m){
                num++;
                i++;
            }
            if(num>=p){
                return true;
            }
        }
        return false;
    }

    class Item {
        int i ;
        int j ;
        int diff ;
        public Item(int i, int j, int diff) {
        this.i = i;
        this.j = j;
        this.diff = diff;
        }
    }
    public int minimizeMax2(int[] nums, int p) {
        if (p == 0) {
            return 0;
        }
        Arrays.sort(nums);
        Item[] items = new Item[nums.length - 1];
        int index = 0;
        items[index++] = new Item(0, 1, nums[1] - nums[0]);
        for (int i = 1; i < nums.length - 1; i++) {
            items[index++] = new Item(i, i + 1, nums[i + 1] - nums[i]);
        }
        Arrays.sort(items, Comparator.comparingInt(x -> x.diff));
        Set<Integer> set = new HashSet<>();
        for (Item item : items) {
            if (set.size() >= 2 * p) {
                return item.diff;
            }
        }
        return 0;
    }


    public int minimizeMax3(int[] nums, int p) {
        if (p == 0) {
            return 0;
        }
        Arrays.sort(nums);
        int[][] arr = new int[p+1][nums.length];
        for (int i = 1; i < arr[0].length; i++) {
            if (i == 1) {
                arr[1][i] = nums[i] - nums[i - 1];
            } else {
                arr[1][i] = Math.min(nums[i] - nums[i - 1], arr[1][i - 1]);
            }
        }

        for (int i = 2; i < arr.length; i++) {
            int j = 2 * i - 1;
            arr[i][j] = Math.max(arr[i - 1][j - 2], nums[j] - nums[j - 1]);
            for (j = 2 * i; j < arr[i].length; j++) {
                arr[i][j] = Math.min(Math.max(arr[i - 1][j - 2], nums[j] - nums[j - 1]), arr[i][j - 1]);
            }
        }
        int ans = Integer.MAX_VALUE;
        for (int i = p*2-1; i < arr[0].length; i++) {
            ans = Math.min(ans, arr[p][i]);
        }
        return ans;
    }
}
