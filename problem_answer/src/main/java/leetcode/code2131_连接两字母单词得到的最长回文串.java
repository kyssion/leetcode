package leetcode;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class code2131_连接两字母单词得到的最长回文串 {
    public static void main(String[] args) {
        System.out.println(new code2131_连接两字母单词得到的最长回文串().longestPalindrome(new String[]{"qo","fo","fq","qf","fo","ff","qq","qf","of","of","oo","of","of","qf","qf","of"}));
    }
    public int longestPalindrome(String[] words) {
        int length = 0;
        Map<String,Integer> map = new HashMap<>();``        `    ``    N
        for(int a=0;a< words.length;a++){
            String key = words[a];
            if(map.containsKey(key)){
                length+=4;
                map.remove(key);
            }else{
                StringBuilder sb = new StringBuilder(words[a]);
                String reversed = sb.reverse().toString();
                map.put(reversed,a);
            }
        }
        return length;
    }
}
