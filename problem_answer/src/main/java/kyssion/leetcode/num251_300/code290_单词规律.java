package kyssion.leetcode.num251_300;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class code290_单词规律 {
    public static void main(String[] args) {
        System.out.println(new code290_单词规律().wordPattern(
                "abba", "dog cat cat dog"
        ));
        System.out.println(new code290_单词规律().wordPattern(
                "abba", "dog cat cat fish"
        ));
        System.out.println(new code290_单词规律().wordPattern(
                "aaaa", "dog cat cat dog"
        ));
        System.out.println(new code290_单词规律().wordPattern(
                "abba", "dog dog dog dog"
        ));
        System.out.println(new code290_单词规律().wordPattern(
                "aba", "dog cat cat"
        ));
    }

    /**
     * 双向绑定 找到一个快速的方法, 先单向绑定,然后判断单项绑定是否有重复数据就能判断双向的时候第二个方法是否有重复
     * @param pattern
     * @param str
     * @return
     */
    public boolean wordPattern(String pattern, String str) {
        if (str == null) {
            return false;
        }
        String[] strArr = str.split(" ");
        if (strArr.length != pattern.length()) {
            return str.equals("") && pattern.equals("");
        }
        String[] map = new String[26];
        char[] patternArr = pattern.toCharArray();
        Set<String> strings = new HashSet<>();
        for (int a = 0; a < patternArr.length; a++) {
            if (map[patternArr[a]-'a'] == null) {
                map[patternArr[a]-'a'] = strArr[a];
            } else {
                String maper = map[patternArr[a]-'a'];
                if (!maper.equals(strArr[a])) {
                    return false;
                }
            }
        }
        for(String s:map){
            if(s==null){
                continue;
            }
            if(!strings.contains(s)){
                strings.add(s);
            }else{
                return false;
            }
        }
        return true;
    }
}
