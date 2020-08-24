package leetcode.num451_500;

import java.util.Arrays;

public class code459_重复字符串 {


    /**
     * 这一道问题非常有意思 ,  用的是旋转数组的特殊性值 ,  如果 x 中间有循环节 , 那么  两个 x+x 拼接起来之后 , 第一个循环节移到后面就不会出现问题
     * 那么我们吧第一个字符破坏掉去寻找下一个满足的位置就行了 ,
     * 这个思路非常巧妙 , 源于循环特性的限制 , 很扩展思路啊
     * @param s
     * @return
     */
    public boolean repeatedSubstringPattern(String s) {
        return (s + s).indexOf(s, 1) != s.length();
    }


        class Solution {
        public boolean repeatedSubstringPattern(String s) {
            return kmp(s + s, s);
        }

        public boolean kmp(String query, String pattern) {
            int n = query.length();
            int m = pattern.length();
            int[] fail = new int[m];
            Arrays.fill(fail, -1);
            for (int i = 1; i < m; ++i) {
                int j = fail[i - 1];
                while (j != -1 && pattern.charAt(j + 1) != pattern.charAt(i)) {
                    j = fail[j];
                }
                if (pattern.charAt(j + 1) == pattern.charAt(i)) {
                    fail[i] = j + 1;
                }
            }
            int match = -1;
            for (int i = 1; i < n - 1; ++i) {
                while (match != -1 && pattern.charAt(match + 1) != query.charAt(i)) {
                    match = fail[match];
                }
                if (pattern.charAt(match + 1) == query.charAt(i)) {
                    ++match;
                    if (match == m - 1) {
                        return true;
                    }
                }
            }
            return false;
        }
    }
}
