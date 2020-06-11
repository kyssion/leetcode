package leetcode.num651_700;

import java.util.HashMap;
import java.util.Map;

public class code697_数组的度 {

    public static void main(String[] args) {
        System.out.println(new code697_数组的度().findShortestSubArray(
                new int[]{
                        1,1
                }
        ));
    }

    public int findShortestSubArray(int[] nums) {
        Map<Integer,int[]> before = new HashMap<>();
        int maxLength = 1;
        int max = 1;
        for (int a=0;a<nums.length;a++){
            if(before.containsKey(nums[a])){
                int[] data = before.get(nums[a]);
                int nowMax = ++data[1];
                int nowLength = a-data[0]+1;
                if(nowMax>max){
                    maxLength = nowLength;
                    max = nowMax;
                }else{
                    if(nowMax==max){
                        if(maxLength>nowLength){
                            maxLength = nowLength;
                        }
                    }
                }
            }else{
                before.put(nums[a], new int[]{
                        a,1
                });
            }
        }
        return maxLength;
    }
}
