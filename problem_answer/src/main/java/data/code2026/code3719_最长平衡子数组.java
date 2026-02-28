package data.code2026;

import java.util.HashMap;
import java.util.Map;

public class code3719_最长平衡子数组 {
    public static void main(String[] args) {
        System.out.println(new code3719_最长平衡子数组().longestBalanced(
                new int[]{
                        1,2,3,2
                }
        ));
    }
    public int longestBalanced(int[] nums) {
        int[] map = new int[100001];
        int maxLength = 0;
        int oNum = 0;
        int jNum = 0;
        for(int i= 0;i<nums.length;i++){
            int[] mapDelete = new int[100001];
            if(map[nums[i]]==0){
                if(nums[i]%2==0){
                    oNum++;
                }else{
                    jNum++;
                }
            }
            map[nums[i]]++;
            int newO = oNum;
            int newJ = jNum;
            for(int j = 0;j<i;j++){
                if(newO==newJ){
                    maxLength = Math.max(maxLength,i-j+1);
                    break;
                }else{
                    mapDelete[nums[j]]++;
                    if(mapDelete[nums[j]]==map[nums[j]]){
                        if(nums[j]%2==0){
                            newO--;
                        }else{
                            newJ--;
                        }
                    }
                }
            }
        }
        return maxLength;
    }

}
