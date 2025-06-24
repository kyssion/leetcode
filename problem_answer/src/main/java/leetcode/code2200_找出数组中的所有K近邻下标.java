package leetcode;

import java.util.ArrayList;
import java.util.List;

public class code2200_找出数组中的所有K近邻下标 {
    public static void main(String[] args) {
        System.out.println(new code2200_找出数组中的所有K近邻下标().findKDistantIndices(
                new int[]{
                        3,4,9,1,3,9,5
                },9,1
        ));
    }
    public List<Integer> findKDistantIndices(int[] nums, int key, int k) {
        List<Integer> ans = new ArrayList<>();
        for(int i=0,left = -1, right =-1;i<nums.length;i++){
            if(nums[i]==key){
                left = Math.max(right+1,i-k);
                right = Math.min(nums.length-1,i+k);
                int a = left;
                int b = right;
                while(a<=b){
                    ans.add(a);
                    a++;
                }
            }
        }
        return ans;
    }
}
