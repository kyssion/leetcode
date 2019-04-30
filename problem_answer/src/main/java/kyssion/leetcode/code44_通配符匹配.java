package kyssion.leetcode;

public class code44_通配符匹配 {
    public static void main(String[] args) {
        System.out.println(new code44_通配符匹配().isMatch(
                "abbabaaabbabbaababbabbbbbabbbabbbabaaaaababababbbabababaabbababaabbbbbbaaaabababbbaabbbbaabbbbababababbaabbaababaabbbababababbbbaaabbbbbabaaaabbababbbbaababaabbababbbbbababbbabaaaaaaaabbbbbaabaaababaaaabb"
                , "**aa*****ba*a*bb**aa*ab****a*aaaaaa***a*aaaa**bbabb*b*b**aaaaaaaaa*a********ba*bbb***a*ba*bb*bb**a*b*bb"
        ));

    }

    /**
     * 简单递归算法会超时
     * @param s
     * @param p
     * @return
     */
    public boolean isMatch(String s, String p) {
        return ans(s.toCharArray(), p.toCharArray(), 0, 0);
    }

    public boolean ans(char[] s, char[] p, int sindex, int pindex) {
        if (pindex == p.length && sindex == s.length) {
            return true;
        } else if (pindex == p.length && sindex < s.length) {
            return false;
        } else {
            if (sindex == s.length && p[pindex] != '*') {
                return false;
            }
            if (p[pindex] == '*') {
                while (pindex < p.length && p[pindex] == '*') {
                    pindex++;
                }
                for (int a = 0; a + sindex <= s.length; a++) {
                    if (sindex + a < s.length && pindex < p.length && (s[sindex + a] == p[pindex] || p[pindex] == '?')) {
                        if (ans(s, p, sindex + a + 1, pindex + 1)) {
                            return true;
                        }
                    } else if (ans(s, p, sindex + a, pindex)) {
                        return true;
                    }
                }
            } else if (p[pindex] == '?' || p[pindex] == s[sindex]) {
                return ans(s, p, sindex + 1, pindex + 1);
            }
            return false;
        }
    }
}
