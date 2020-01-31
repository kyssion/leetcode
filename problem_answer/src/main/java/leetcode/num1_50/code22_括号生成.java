package leetcode.num1_50;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * 给出 n 代表生成括号的对数，请你写出一个函数，使其能够生成所有可能的并且有效的括号组合。
 *
 * 例如，给出 n = 3，生成结果为：
 *
 * [
 * "((()))",
 * "(()())",
 * "(())()",
 * "()(())",
 * "()()()"
 * ]
 */

//TODO 好好体会递归的感觉
public class code22_括号生成 {
    public static void main(String[] args) {
        System.out.println(new code22_括号生成().generateParenthesis2(4));
    }

    /**
     * 递归使用
     *
     * @param n
     * @return
     */
    public List<String> generateParenthesis(int n) {
        Set<String> ans = new HashSet<>();
        char[] item = new char[n * 2];
        getList(ans, n, 0, 0, item, 0);
        return new ArrayList<>(ans);
    }

    private void getList(Set<String> ans, int n, int left, int right, char[] st, int length) {
        if (left == n && right == n) {
            ans.add(new String(st, 0, length));
        }
        if (left < n) {
            st[length] = '(';
            getList(ans, n, left + 1, right, st, length + 1);
        }
        while (left > right) {
            st[length++] = ')';
            right++;
            getList(ans, n, left, right, st, length);
        }
    }

    public List<String> generateParenthesis2(int n) {
        List<String> ans = new ArrayList<>();
        char[] item = new char[n * 2];
        getAns(ans, n, 0, 0, item, 0);
        return ans;
    }

    private void getAns(List<String> ans, int n, int left, int right, char[] item, int length) {
        if (left == n) {
            while (right < left) {
                item[length++] = ')';
                right++;
            }
            ans.add(new String(item, 0, length));
            return;
        }
        item[length] = '(';
        getAns(ans, n, left + 1, right, item, length + 1);
        if (right < left) {
            item[length] = ')';
            getAns(ans, n, left, right + 1, item, length + 1);
        }
    }
}
