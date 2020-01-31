package leetcode.num401_450;

import java.util.ArrayList;
import java.util.List;

public class code448_找到所有数组中消失的数字 {

    public static void main(String[] args) {
        System.out.println(
                new code448_找到所有数组中消失的数字().findDisappearedNumbers(
                        new int[]{
                                4,3,2,7,8,2,3,1
                        }
                )
        );
    }

    /**
     * 一种变体，找到所有的重复数字
     * @param nums
     * @return
     */
    public List<Integer> findDisappearedNumbers1(int[] nums) {
        for (int a=0;a<nums.length;a++){
            nums[a]--;
        }
        int index = 0;
        List<Integer> ans = new ArrayList<>();
        while(index<nums.length){
           if(nums[index]==index||nums[index]==-1){
               index++;
               continue;
           }
           if(nums[nums[index]]==nums[index]||nums[nums[index]]==index){
               ans.add(nums[index]+1);
               nums[index]=-1;
           }else{
               exchange(nums,index,nums[index]);
           }
        }
        return ans;
    }

    public void exchange(int[] nums,int i,int j){
        int index = nums[i];
        nums[i] = nums[j];
        nums[j] = index;
    }

    /**
     * 一位算法注意下表转化
     * @param nums
     * @return
     */
    public List<Integer> findDisappearedNumbers(int[] nums) {
        for (int a = 0; a < nums.length; a++) {
            nums[a]--;
        }
        int index = 0;
        while(index<nums.length){
            if(nums[index]==index){
                index++;
                continue;
            }
            exchange(nums,nums[index],index);
            if(nums[nums[index]]==nums[index]){
                index++;
            }
        }
        List<Integer> ans = new ArrayList<>();
        for (int a=0;a<nums.length;a++){
            if(nums[a]!=a){
                ans.add(a+1);
            }
        }
        return ans;
    }

}
