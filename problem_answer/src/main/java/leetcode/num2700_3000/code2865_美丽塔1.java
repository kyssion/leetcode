package leetcode.num2700_3000;

import leetcode.util.BuildUtil;
import leetcode.util.ShowUtil;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class code2865_美丽塔1 {

    public static void main(String[] args) {
        System.out.println(new code2865_美丽塔1().sumIndicesWithKSetBits(
                BuildUtil.createIntegerList(new int[]{5,10,1,5,2,1}),1
        ));
    }

    public int sumIndicesWithKSetBits(List<Integer> nums, int k) {
        int ans = 0;
        for(int a=0;a<nums.size();a++){
            if(BitCount2(a)==k){
                ans+= nums.get(a);
            }
        }
        return ans;
    }

    public int BitCount2( int n) {
         int c =0 ;
        for (c =0; n!=0; ++c)
        {
            n &= (n -1) ; // 清除最低位的1
        }
        return c ;
    }

    // 没啥就是单调数组

    public long maximumSumOfHeights(List<Integer> maxHeights) {
        long[] leftMax = getMaxArr(maxHeights);
        Collections.reverse(maxHeights);
        long[] rightMax = getMaxArr(maxHeights);
        Collections.reverse(maxHeights);
        long maxLength = 0;int size = maxHeights.size()-1;
        for (int a=0;a<maxHeights.size();a++){
            maxLength = Math.max(maxLength,leftMax[a]+rightMax[size-a]-maxHeights.get(a));
        }
        return maxLength;
    }
    public long[] getMaxArr(List<Integer> maxHeights){
        long[] ans = new long[maxHeights.size()];
        int[] stack = new int[maxHeights.size()];
        int index = 0;
        for (int a=0;a<maxHeights.size();a++){
            long nowValue = maxHeights.get(a);
            while(index>0 && maxHeights.get(stack[index-1])>nowValue){
                index--;
            }
            ans[a] = index==0?nowValue*(a+1): ans[stack[index-1]]+nowValue*(a-stack[index-1]);
            stack[index++] = a;
        }
        return ans;
    }
}
