package leetcode.num201_250;

import java.util.ArrayList;
import java.util.List;

public class code228_汇总区间 {
    public static void main(String[] args) {
        List<String> ll
                = new code228_汇总区间().summaryRangesV2(
                new int[]{
                        -2147483648,-2147483647,2147483647
                }
        );
        System.out.println();
    }

    public List<String> summaryRanges(int[] nums) {
        if (nums.length == 0) {
            return new ArrayList<>();
        }
        List<String> list = new ArrayList<>();
        if (nums.length == 1) {
            list.add("" + nums[0]);
            return list;
        }
        int start = 0;
        int end = 1;
        while (end < nums.length) {
            if (nums[end] != nums[end - 1] + 1) {
                if (start == end - 1) {
                    list.add("" + nums[start]);
                } else {
                    list.add("" + nums[start] + "->" + nums[end-1]);
                }
                start = end;
            }
            end++;
        }
        if (start == end - 1) {
            list.add("" + nums[start]);
        } else {
            list.add("" + nums[start] + "->" + nums[end-1]);
        }
        return list;
    }



    // 2023-
    public List<String> summaryRangesV2(int[] nums) {
        List<String> ans = new ArrayList<>();
        if (nums.length == 0){
            return ans;
        }
        int before = 0;
        for (int a=1;a<nums.length;a++){
            if(nums[a]>1+nums[a-1]){
                if (before>=a-1){
                    ans.add(String.valueOf(nums[before]));
                }else{
                    ans.add(nums[before]+"->"+nums[a-1]);
                }
                before = a;
            }
        }
        ans.add(before==nums.length-1?String.valueOf(nums[before]):nums[before]+"->"+nums[nums.length-1]);
        return ans;
    }

}
