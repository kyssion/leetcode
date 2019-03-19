package kyssion.leetcode;

import javax.swing.plaf.SliderUI;

/**
 * 给定一个字符串 (s) 和一个字符模式 (p)。实现支持 '.' 和 '*' 的正则表达式匹配。
 * <p>
 * '.' 匹配任意单个字符。
 * '*' 匹配零个或多个前面的元素。
 * 匹配应该覆盖整个字符串 (s) ，而不是部分字符串。
 * <p>
 * 说明:
 * <p>
 * s 可能为空，且只包含从 a-z 的小写字母。
 * p 可能为空，且只包含从 a-z 的小写字母，以及字符 . 和 *。
 * 示例 1:
 * <p>
 * 输入:
 * s = "aa"
 * p = "a"
 * 输出: false
 * 解释: "a" 无法匹配 "aa" 整个字符串。
 * 示例 2:
 * <p>
 * 输入:
 * s = "aa"
 * p = "a*"
 * 输出: true
 * 解释: '*' 代表可匹配零个或多个前面的元素, 即可以匹配 'a' 。因此, 重复 'a' 一次, 字符串可变为 "aa"。
 * 示例 3:
 * <p>
 * 输入:
 * s = "ab"
 * p = ".*"
 * 输出: true
 * 解释: ".*" 表示可匹配零个或多个('*')任意字符('.')。
 * 示例 4:
 * <p>
 * 输入:
 * s = "aab"
 * p = "c*a*b"
 * 输出: true
 * 解释: 'c' 可以不被重复, 'a' 可以被重复一次。因此可以匹配字符串 "aab"。
 * 示例 5:
 * <p>
 * 输入:
 * s = "mississippi"
 * p = "mis*is*p*."
 * 输出: false
 */
public class code10_正则表达式匹配 {

    public static void main(String[] args) {
        System.out.println(new code10_正则表达式匹配().isMatch("aabaaaaaassd", "a*s*d"));
    }


    /**
     * 模式串匹配算法 1. 玄学递归法
     *
     * @param s
     * @param p
     * @return
     */
    public boolean isMatch(String s, String p) {
        char[] schars = (s + "?").toCharArray();//增加一个数组位置处理结尾a*这种情况
        char[] pchars = (p + "?").toCharArray();
        return canPans(schars, pchars, 0, 0);
    }

    private boolean canPans(char[] schars, char[] pchars, int sIndex, int pIndex) {
        if (schars[sIndex] == '?' && pchars[pIndex] == '?') {
            return true;
        }
        if (pchars[pIndex] == '?' && schars[sIndex] != '?') {
            return false;
        }
        char pNowChar = pchars[pIndex];
        char pNextChar = pchars[pIndex + 1];
        if (pNextChar == '*') {
            int index = 0;
            while (true) {
                boolean can = canPans(schars, pchars, sIndex + index, pIndex + 2);
                if (can) {
                    return true;
                }
                if ((pNowChar == '.' && schars[sIndex + index] != '?')
                        || (schars[sIndex + index] != '?' && schars[sIndex + index] == pNowChar)) {
                    index++;
                } else {
                    return canPans(schars, pchars, sIndex + index, pIndex + 2);
                }
            }
        } else {
            if (schars[sIndex] != '?' && (pNowChar == '.' || pNowChar == schars[sIndex])) {
                return canPans(schars, pchars, sIndex + 1, pIndex + 1);
            } else {
                return false;
            }
        }
    }
}
