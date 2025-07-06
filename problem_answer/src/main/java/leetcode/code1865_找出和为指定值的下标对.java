package leetcode;

import java.util.HashMap;
import java.util.Map;

public class code1865_找出和为指定值的下标对 {
    class FindSumPairs {
        int[] num1;
        int[] num2;
        Map<Integer,Integer> numTimes = new HashMap<>();
        public FindSumPairs(int[] nums1, int[] nums2) {
            this.num1 =nums1;
            this.num2=nums2;
            for (int j : nums2) {
                numTimes.put(j, numTimes.getOrDefault(j, 0) + 1);
            }
        }

        public void add(int index, int val) {
            int addNum = num2[index];
            int newNum = addNum+val;
            numTimes.put(addNum, Math.max(numTimes.getOrDefault(addNum, 0) - 1,0));
            numTimes.put(newNum, numTimes.getOrDefault(newNum, 0) + 1);
            num2[index] = newNum;
        }

        public int count(int tot) {
            int ans = 0;
            for (int i : num1) {
                int num = numTimes.getOrDefault(tot - i, 0);
                ans += num;
            }
            return ans;
        }
    }

}
