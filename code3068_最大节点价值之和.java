import java.util.ArrayList;
import java.util.List;

public class code3068_最大节点价值之和 {
    public long maximumValueSum(int[] nums, int k, int[][] edges) {
        long res =0;
        int cnt = 0;
        long delete = Long.MAX_VALUE;
        long addNum = Long.MIN_VALUE;
        for (int num : nums) {
            if ((num ^ k) > num) {
                res += num ^ k;
                cnt++;
                delete = Math.min((num ^ k) - num, delete);
            } else {
                res += num;
                addNum = Math.max((num ^ k)-num, addNum);
            }
        }
        //偶数次
        if (cnt % 2 == 0){
            return res;
        }else {
            return Math.max(res-delete,res+addNum);
        }
    }
    public List<Integer> findWordsContaining(String[] words, char x) {
        List<Integer> result = new ArrayList<>();
        String tagertStr = String.valueOf(x);
        for (int i = 0; i < words.length; i++) {
            String s = words[i];
            if (s.contains(tagertStr)) {
                result.add(i);
            }
        }
        return result;

    }
}
