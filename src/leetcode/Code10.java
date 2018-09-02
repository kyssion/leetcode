package leetcode;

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
public class Code10 {

    public static void main(String[] args) {
        System.out.println(new Code10().isMatch("f", ".*x*"));
        System.out.println(new Code10().isMatch("aab", "c*a*b"));
        System.out.println(new Code10().isMatch("bbbba", ".*a*a"));
        System.out.println(new Code10().isMatch("aabcbcbcaccbcaabc", ".*a*aa*.*b*.c*.*a*"));
        System.out.println(new Code10().isMatch("aabcbcbcaccbcaabc", ".*a*"));
        System.out.println(new Code10().isMatch("abcaaaaaaabaabcabac", ".*ab.a.*a*a*.*b*b*"));
        System.out.println(new Code10().isMatch("mississippi", "mis*is*ip*."));
        System.out.println(new Code10().isMatch3("abbbcbbb","ab*"));
    }

    public boolean isMatch(String s, String p) {
        char[] schars = (s + "?").toCharArray();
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


    /**
     * @param s
     * @param p
     * @return
     */
    public boolean isMatch3(String s, String p) {
        boolean[] match = new boolean[s.length() + 1];
        match[s.length()] = true;
        for (int i = p.length() - 1; i >= 0; i--) {
            if (p.charAt(i) == '*') {
                //如果是星号，从后往前匹配
                for (int j = s.length() - 1; j >= 0; j--) {
                    match[j] = match[j] || (match[j + 1] && (p.charAt(i - 1) == '.' || (p.charAt(i - 1) == s.charAt(j))));
                }
                //记得把i多减1，因为星号是和其前面的字符匹配使用
                i--;
            } else {
                //如果不是星号，从前往后匹配
                for (int j = 0; j < s.length(); j++) {
                    match[j] = match[j + 1] && (p.charAt(i) == '.' || (p.charAt(i) == s.charAt(j)));
                }
                //只要试过了pattern中最后一个字符，就要把match【s。length（）】置为false
                //match[s.length()] = false;
            }
        }
        return match[0];
    }
}
