package kyssion.leetcode.num251_300;

import java.util.ArrayList;
import java.util.List;

public class code301_删除无效花括号 {

    public static void main(String[] args) {
        List<String> strings = new code301_删除无效花括号().removeInvalidParentheses(
                ")("
        );
        System.out.println();
    }

    List<String> ans = new ArrayList<>();

    public void dfs(String s, char c, int last) {
        int cnt = 0;
        for (int i = 0; i < s.length(); i++) {
            char sc = s.charAt(i);
            if (sc != '(' && sc != ')') {
                continue;
            }
            cnt += (sc == c ? 1 : -1);
            if (cnt <= 0) {
                continue;
            }
            for (int j = last; j <= i; j++) {
                if (s.charAt(j) == c && (j == last || s.charAt(j) != s.charAt(j - 1))) {
                    dfs(s.substring(0, j) + s.substring(j + 1), c, j);
                }
            }
            return;
        }
        //这个代码很巧妙
        String rs = new StringBuilder(s).reverse().toString();
        if (c == ')') {
            dfs(rs, '(', 0);
        } else if (c == '(') {
            ans.add(rs);
        }
    }

    /**
     * 解法1 这个方法其实是递归法
     * 很佛悉的算法, 感觉没有好办法量化复杂度 理论上比0(n2)复杂度要低
     * <p>
     * 思路是这样的 找到一个非法字符,去除掉,然后再遍历去除非法后的字符判断几个->每一层都是删除的一个数字
     * 边界判断 首先判断 ) 是否可以成功
     * 然后就是 ( 是用来校验是否成功的
     *
     * 其实括号问题是有通解的,算完正向的逆向的其实就是字符串reserve!!!
     * @param s
     * @return
     */
    public List<String> removeInvalidParentheses(String s) {
        dfs(s, ')', 0);
        return ans;
    }


    /**
     * 这个思路就很正常了,找到最小修改数量,然后递归删除就行了
     * 扎到需要删除几个( 几个 ) 然后处理就行了
     */
    private List<String> resList = new ArrayList<>();

    public List<String> removeInvalidParentheses2(String s) {
        int[] mis = misplaced(s);
        dfs(s, 0, "", mis[0], mis[1]);
        return resList;
    }

    private void dfs(String s, int i, String t, int lc, int rc) {
        if (lc < 0 || rc < 0) return;
        if (i == s.length()) {
            int[] mis = misplaced(t);
            if (lc == 0 && rc == 0 && mis[0] == 0 && mis[1] == 0)
                resList.add(t);
            return;
        }
        char ch = s.charAt(i);
        dfs(s, i + 1, t + ch, lc, rc);
        if (ch == '(') {
            while (i < s.length() - 1 && s.charAt(i + 1) == '(' && lc > 0) {
                i++;
                lc--;
            }
            dfs(s, i + 1, t, lc - 1, rc);
        } else if (ch == ')') {
            while (i < s.length() - 1 && s.charAt(i + 1) == ')' && rc > 0) {
                i++;
                rc--;
            }
            dfs(s, i + 1, t, lc, rc - 1);
        }
    }

    private int[] misplaced(String s) {
        int lc = 0, rc = 0;
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch == ')') {
                if (lc == 0) rc++;
                else lc--;
            } else if (ch == '(') {
                lc++;
            }
        }
        return new int[]{lc, rc};
    }

}
