package leetcode;

import java.util.Arrays;

public class code3085_成为K特殊字符串需要删除的最少字符数 {
    public int minimumDeletions(String word, int k) {
        int[] map = new int[26];
        for(int i=0;i<word.length();i++) {
            map[word.charAt(i)-'a']++;
        }
        Arrays.sort(map);
        int ans = Integer.MAX_VALUE;
        for(int i=0,before=0;i<26;i++) {
            int newNum = 0;
            for(int j=i+1;j<26;j++) {
                if(map[i]+k>=map[j]){
                    continue;
                }
                newNum=newNum+map[j]-(map[i]+k);
            }
            ans = Math.min(ans,newNum+before);
            before = before+map[i];
        }
        return ans;
    }
}
