package leetcode;

import java.util.HashMap;
import java.util.Map;

public class code2537_统计好子数组的数目 {
    public static void main(String[] args) {
//        System.out.println(new code2537_统计好子数组的数目().countGood(new int[]{1,1,1,1,1},10));
        System.out.println(new code2537_统计好子数组的数目().countGood(new int[]{1,7,1,2,1,4,1,7,2,1},2));

    }
    public long countGood(int[] nums, int k) {
        long ans = 0;
        Map<Integer,Integer> map  = new HashMap<>();
        for (int a=0,b = 1, left=0,d = 0;a< nums.length;a++){
            int nowNum = map.getOrDefault(nums[a],0);
            nowNum++;
            map.put(nums[a],nowNum);
            if(nowNum>=2){
                d = d-getIndex(nowNum-1)+getIndex(nowNum);
                if(d>=k){
                    while(left<nums.length){
                        int leftNum = map.get(nums[left]);
                        int tryD = d-getIndex(leftNum)+getIndex(leftNum-1);
                        if(tryD<k){
                            break;
                        }
                        map.put(nums[left],leftNum-1);
                        d=tryD;
                        left++;
                        b++;
                    }
                }
            }
            if(d>=k){
                ans = ans+b;
            }
        }
        return ans;
    }
    public int getIndex(int x){
        return (x)*(x-1)/2;
    }
}
