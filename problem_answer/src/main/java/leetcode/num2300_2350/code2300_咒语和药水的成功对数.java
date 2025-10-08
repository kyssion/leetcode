package leetcode.num2300_2350;

import java.util.Arrays;

public class code2300_咒语和药水的成功对数 {

    public static void main(String[] args) {
//        var ans = new code2300_咒语和药水的成功对数().successfulPairs(
//                new int[]{15,39,38,35,33,25,31,12,40,27,29,16,22,24,7,36,29,34,24,9,11,35,21,3,33,10,9,27,35,17,14,3,35,35,39,23,35,14,31,7},
//                new int[]{25,19,30,37,14,30,38,22,38,38,26,33,34,23,40,28,15,29,36,39,39,37,32,38,8,17,39,20,4,39,39,7,30,35,29,23},
//                317
//        );
//        var ans = new code2300_咒语和药水的成功对数().successfulPairs(
//                new int[]{10,5,1,3},
//                new int[]{1,2,3,4,5},
//                7
//        );
        var ans = new code2300_咒语和药水的成功对数().successfulPairs(
                new int[]{3, 1, 2},
                new int[]{8, 5, 8},
                16
        );
        System.out.println();
    }

    public int[] successfulPairsV2(int[] spells, int[] potions, long success) {
        Arrays.sort(potions);
        int[][] spellsV2 = new int[spells.length][2];
        for (int i = 0; i < spells.length; i++) {
            spellsV2[i][0] = spells[i];
            spellsV2[i][1] = i;
        }
        Arrays.sort(spells);
        Arrays.sort(spellsV2, (i, j) -> {
            return j[0] - i[0];
        });
        double ji = success;
        int left = 0;
        int right = 0;
        while (left < spellsV2.length) {
            double yingzi = spellsV2[left][0];
            int findItem = (int) Math.ceil(ji / yingzi);
            while (right < potions.length) {
                right++;
            }
            spells[spellsV2[left][1]] = potions.length - right + 1;
            left++;
        }
        return spells;
    }

    // 二分 超时
    public int[] successfulPairsV4(int[] spells, int[] potions, long success) {
        Arrays.sort(potions);
        double ji = success;
        for (int i = 0; i < spells.length; i++) {
            double yingzi = spells[i];
            int findItem = (int) Math.ceil(ji / yingzi);
            int ans = binarySearch(potions, findItem);
            if (ans == -1) {
                spells[i] = 0;
                continue;
            }
            spells[i] = potions.length - ans;
        }
        return spells;
    }

    int binarySearch(int[] arr, int target) {
        int low = 0;
        int high = arr.length - 1;
        while (low < high) {
            int mid = (low + high) / 2;
            if (arr[mid] == target) {
                high = mid;
            } else if (arr[mid] > target) {
                high = mid - 1;
            } else if (arr[mid] < target) {
                low = mid + 1;
            }
        }
        if (arr[low] < target) {
            return low < arr.length - 1 ? low + 1 : -1;
        }
        return low;
    }

    // todo 这个二分思路更好... ...  就是一种逻辑我要 A ， 那么我先找到A ， 然后在看看看有没有更好的
    public int binarySearch(int[] arr, int lo, int hi, long target) {
        int res = hi + 1;
        while (lo <= hi) {
            int mid = (hi + lo) / 2;
            if (arr[mid] > target) {
                res = mid;
                hi = mid - 1;
            } else {
                lo = mid + 1;
            }
        }
        return res;
    }

    public int[] successfulPairs(int[] spells, int[] potions, long success) {
        int maxNum = 0;
        for(int potion : potions){
            maxNum = Math.max(maxNum, potion);
        }
        // 记录所有的numMaps的数量
        int[] numMaps = new int[maxNum+1];
        for (int potion : potions) {
            numMaps[potion]++;
        }
        // 从后向前遍历记录比当前值的数值>=有多少个
        for(int i=maxNum-1;i>=0;i--){
            numMaps[i] =numMaps[i]+ numMaps[i+1];
        }
        for(int i=0;i<spells.length;i++){
            int k = Math.toIntExact((success - 1) / spells[i] + 1); // 不用向上取整的方法 todo 这里是怎么想到的
            spells[i] =  k <= maxNum ? numMaps[(int)k] : 0;
        }
        return spells;
    }
}
