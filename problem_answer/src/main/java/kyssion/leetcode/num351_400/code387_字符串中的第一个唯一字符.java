package kyssion.leetcode.num351_400;

import java.util.Arrays;

public class code387_字符串中的第一个唯一字符 {
    public static void main(String[] args) {
        System.out.println(new code387_字符串中的第一个唯一字符().firstUniqChar(
                "aabbcc"
        ));
    }
    public int firstUniqChar(String s) {
        int[] map = new int[26];
        for (int a=0;a<s.length();a++){
            int index = s.charAt(a)-'a';
            if(map[index]==0){
                map[index] = a+1;
            }else{
                map[index] = Integer.MAX_VALUE;
            }
        }
        int index = Integer.MAX_VALUE;
        for (int a=0;a<map.length;a++){
            if(map[a]==0){
                continue;
            }
            index = Math.min(map[a],index);
        }
        return index==Integer.MAX_VALUE?-1:index-1;
    }
    public int firstUniqChar2(String s) {
        int index = -1;
        //反过来，只有26个字符
        for (char ch = 'a'; ch <= 'z'; ch++) {
            int beginIndex = s.indexOf(ch);
            // 从头开始的位置是否等于结束位置，相等说明只有一个，
            if (beginIndex != -1 && beginIndex == s.lastIndexOf(ch)) {
                //取小的，越小代表越前。
                index = (index == -1 || index > beginIndex) ? beginIndex : index;
            }
        }
        return index;
    }

}
