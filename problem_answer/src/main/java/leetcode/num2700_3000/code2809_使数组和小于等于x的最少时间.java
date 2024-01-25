package leetcode.num2700_3000;

import java.util.List;

public class code2809_使数组和小于等于x的最少时间 {

    public static void main(String[] args) {

    }

    public int minimumTime(List<Integer> nums1, List<Integer> nums2, int x) {
        return 1;
    }



    public int alternatingSubarray(int[] nums) {
        int ans = 0;
        int nowLength = 1;
//ab 1
//aba 2
//abab 3+1 4
//ababa 4+2
//ababab 5+3+1 9
//abababa 6+4+2 12
//abababab 7+5+3+1
//ababababa 8+6+4+2
        for(int a =1;a< nums.length;a++){
            if (nowLength%2==0){
                if (nums[a]-nums[a-1]==-1){
                    nowLength++;
                }else{
                    ans= ans+ 0 ; // 见上面的公式 , 如果成功了, 就能获取对应的数据.
                }
            }else{
                if (nums[a]-nums[a-1]==1){
                    nowLength++;
                }else{

                }
            }

        }
        return ans;
    }
}
