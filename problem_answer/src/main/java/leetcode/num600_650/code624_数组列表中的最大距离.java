package leetcode.num600_650;

import java.util.List;
// todo
public class code624_数组列表中的最大距离 {
    public static void main(String[] args) {
        System.out.println(new code624_数组列表中的最大距离().maxDistance(
                List.of(List.of(1,5),List.of(3,4))
        ));
    }
    //  这个算法存在漏洞
    public int maxDistance(List<List<Integer>> arrays) {
        if (arrays == null || arrays.size() <= 1) {
            return 0;
        }
        int minIndex = 0;
        int maxIndex = 0;
        int ans = Integer.MIN_VALUE;
        for (int a=1;a<arrays.size();a++) {
            int nowMin = arrays.get(a).get(0);
            int nowMax = arrays.get(a).get(arrays.get(a).size()-1);
            int beforeMin = arrays.get(minIndex).get(0);
            int beforeMax = arrays.get(maxIndex).get(arrays.get(maxIndex).size()-1);
            if (beforeMin == nowMin && beforeMax == nowMax){
                ans = Math.max(Math.abs(beforeMax-beforeMin),ans);
            }else if (beforeMin == nowMin || (beforeMax == nowMax)){
                ans = Math.max(ans , Math.max(Math.abs(beforeMax-beforeMin),Math.abs(nowMax-nowMin)));
            }else{
                ans = Math.max(ans , Math.max(Math.abs(beforeMax-nowMin),Math.abs(nowMax-beforeMin)));
            }
        }
        return ans;
    }
}
