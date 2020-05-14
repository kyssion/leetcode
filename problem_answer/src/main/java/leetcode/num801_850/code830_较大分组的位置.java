package leetcode.num801_850;

import java.util.ArrayList;
import java.util.List;

public class code830_较大分组的位置 {
    public List<List<Integer>> largeGroupPositions(String S) {
        char[] info = S.toCharArray();
        List<List<Integer>> date = new ArrayList<>();
        int before= 0;
        for (int a=0;a<info.length;a++){
            if(info[a]!=info[before]){
                if(a-before>=3){
                    date.add(getList(before,a-1));
                }
                before = a;
            }
        }
        if(info.length-before>=3){
            date.add(getList(before,info.length-1));
        }
        return date;
    }
    public List<Integer> getList(int a, int b){
        List<Integer> ans = new ArrayList<>();
        ans.add(a);ans.add(b);
        return ans;
    }
}
