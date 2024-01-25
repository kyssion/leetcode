package leetcode.num2700_3000;

import java.util.HashMap;
import java.util.Map;

public class code2744_最大字符串配对数目 {
    public int maximumNumberOfStringPairs(String[] words) {
        Map<String , Boolean> map = new HashMap<>();
        int ans = 0;
        for (String s : words){
            ans= map.containsKey(new StringBuilder(s).reverse().toString())? ans+1:ans;
            map.put(s, true);
        }
        return ans;
    }

}
