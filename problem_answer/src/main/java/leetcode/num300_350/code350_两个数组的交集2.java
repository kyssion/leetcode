package leetcode.num300_350;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class code350_两个数组的交集2 {
    public int[] intersect(int[] nums1, int[] nums2) {
        Map<Integer, Integer> nums1Map = new HashMap<>();
        Map<Integer, Integer> nums2Map = new HashMap<>();
        for (int value : nums1) {
            int index = nums1Map.getOrDefault(value, 0);
            nums1Map.put(value, index + 1);
        }
        for (int i : nums2) {
            int index = nums2Map.getOrDefault(i, 0);
            nums2Map.put(i, index + 1);
        }
        List<Integer> anser = new ArrayList<>();
        for (Map.Entry<Integer, Integer> entry : nums1Map.entrySet()) {
            if (nums2Map.containsKey(entry.getKey())) {
                int number = Math.min(entry.getValue(), nums2Map.get(entry.getKey()));
                for (int a = 0; a < number; a++) {
                    anser.add(entry.getKey());
                }
            }
        }
        int[] ans = new int[anser.size()];
        for (int a=0;a<ans.length;a++){
            ans[a] = anser.get(a);
        }
        return ans;
    }

    /**
     * 注意加加减减 ，  可以优化成一个Map解决
     * @param nums1
     * @param nums2
     * @return
     */
    public int[] intersect2(int[] nums1, int[] nums2) {
        Map<Integer,Integer> map=new HashMap<>();
        for (int i = 0; i <nums1.length ; i++) {
            if (map.containsKey(nums1[i])){
                map.put(nums1[i],map.get(nums1[i])+1);
            }else {
                map.put(nums1[i],1);
            }
        }
        List<Integer> list=new ArrayList<>();
        for (int i = 0; i <nums2.length ; i++) {
            if (map.containsKey(nums2[i]) && map.get(nums2[i])>0){
                list.add(nums2[i]);
                map.put(nums2[i],map.get(nums2[i])-1);
            }
        }
        int[] result=new int[list.size()];
        for (int i = 0; i <result.length ; i++) {
            result[i]=list.get(i);
        }
        return result;
    }
}
