package leetcode.num1001_1100;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class code1002_查找常用字符 {
    public List<String> commonChars(String[] strs) {
        int[] ans = new int[26];
        int[] item = new int[26];
        Arrays.fill(ans,Integer.MAX_VALUE);
        for (String str : strs) {
            char[] arr = str.toCharArray();
            for (char i : arr) {
                item[i - 'a']++;
            }
            for (int i = 0; i < 26; i++) {
                ans[i] = Math.min(item[i], ans[i]);
                item[i] = 0;
            }
        }
        List<String> aList = new ArrayList<>();
        for(int a=0;a<26;a++){
            for(int b=0;b<ans[a];b++){
                aList.add(String.valueOf((char)(a+'a')));
            }
        }
        return aList;
    }
}
