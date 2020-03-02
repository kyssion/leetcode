package leetcode.num101_150;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

public class code128_最长连续序列 {

    public static void main(String[] args) {
        System.out.println(new code128_最长连续序列().longestConsecutive(
                new int[]{
                        3,2,1,400,5,600,4,0
                }
        ));
    }

    /**
     * 使用长度直接定位左右界
     * @param nums
     * @return
     */
    public int longestConsecutive(int[] nums) {
        Map<Integer,Integer> itemMap  = new HashMap();
        int max = 0;
        for (int i : nums){
            if(itemMap.containsKey(i)){
                continue;
            }
            Integer left = itemMap.getOrDefault(i-1,0);
            Integer right = itemMap.getOrDefault(i+1,0);
            int all = left+right+1;
            itemMap.put(i,all);
            itemMap.put(i-left,all);
            itemMap.put(i+right,all);
            max = Math.max(max,all);
        }
        return max;
    }

    class Item{
        int num;
        int length;
    }

    /**
     * 散列确实有的时候有巧妙的方法
     * @param nums
     * @return
     */
    public int longestConsecutive2(int[] nums) {
        if (nums == null || nums.length == 0) {
            return 0;
        }
        HashSet<Integer> seenSet = new HashSet<>();
        for (int num : nums) {
            seenSet.add(num);
        }
        int maxLen = 0;
        for (int num : nums) {
            if (!seenSet.contains(num - 1)) {
                int count = 1;
                for (int i = num + 1; seenSet.contains(i); i++) {
                    count++;
                }
                maxLen = Math.max(maxLen, count);
            }
        }

        return maxLen;
    }
}
