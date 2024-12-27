package leetcode.num3000;

import java.util.Arrays;

public class code3159_查询数组中元素的出现位置 {
    public static void main(String[] args) {
        System.out.println(new code3159_查询数组中元素的出现位置().occurrencesOfElement(new int[]{1,3,1,7},new int[]{1,3,2,4},1));
    }
    public int[] occurrencesOfElement(int[] nums, int[] queries, int x) {
        int[] numIndex = new int[nums.length];
        Arrays.fill(numIndex, -1);
        int findIndex = 0;
        for (int a=0;a<nums.length;a++){
            if(nums[a]==x){
                numIndex[findIndex++]=a;
            }
        }
        int[] ans = new int[queries.length];
        for (int i=0;i<queries.length;i++){
            if(queries[i]>queries.length||numIndex[queries[i]-1]==-1){
                ans[i]=-1;
            }else{
                ans[i]=numIndex[queries[i]-1];
            }
        }
        return ans;
    }
}
