package kyssion.leetcode.num300_350;

import java.util.*;

public class code349_两个数组的交集 {
    public static void main(String[] args) {
        int[] iii = new code349_两个数组的交集().intersection(
                new int[]{
                        4,9,5
                },new int[]{
                        9,4,9,8,4
                }
        );
    }
    public int[] intersection(int[] nums1, int[] nums2) {
        Set<Integer> set = new HashSet<>();
        for (int a=0;a<nums1.length;a++){
            set.add(nums1[a]);
        }
        List<Integer> list = new ArrayList<>();
        for(int a=0;a<nums2.length;a++){
            if(set.contains(nums2[a])){
                list.add(nums2[a]);
                set.remove(nums2[a]);
            }
        }
        int[] item = new int[list.size()];
        int a=0;
        for(Integer i:list){
            item[a]=i;
            a++;
        }
        return item;
    }
}
