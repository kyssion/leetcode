package kyssion.leetcode.num401_450;

import java.util.ArrayList;
import java.util.List;

public class code442_数组中重复的数据 {

    public static void main(String[] args) {
        new code442_数组中重复的数据().findDuplicates(
                new  int[]{
                        1,2,2,3,4,5
                }
        );
    }

    public List<Integer> findDuplicates(int[] nums) {
        for(int a=0;a<nums.length;a++){
            if(nums[a]-1<=a){
                continue;
            }
            while(nums[a]-1>a&&nums[a]!=nums[nums[a]-1]){
                exchange(nums,nums[a]-1,a);
            }
        }

        List<Integer> list = new ArrayList<>();

        for (int a=0;a<nums.length;a++){
            if(nums[a]-1!=a){
                list.add(nums[a]);
            }
        }
        return list;
    }

    private void exchange(int[] nums,int i1,int i2) {
        int a= nums[i1];
        nums[i1] = nums[i2];
        nums[i2] = a;
    }

}
