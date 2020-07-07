package leetcode.num151_200;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class code163_缺失的区间{
    public List<String> findMissingRanges(int[] nums, int lower, int upper) {
        if(nums.length==0){
            return lower==upper? Collections.singletonList("" + lower) :Collections.singletonList(lower+"->"+upper);
        }
        List<String> ans = new ArrayList<>();
        if(nums[0]!=lower){
            ans.add(getStr(lower,nums[0]-1));
        }
        for(int a=1;a<nums.length;a++){
            int before = nums[a-1];
            int now = nums[a];
            if(now==before||before+1==now){
                continue;
            }
            ans.add(getStr(before+1,now-1));
        }
        if(nums[nums.length-1]!=upper){
            ans.add(getStr(nums[nums.length-1]+1,upper));
        }
        return ans;
    }

    public String getStr(int before , int end){
        return before==end? "" + before :before+"->"+end;
    }
}
