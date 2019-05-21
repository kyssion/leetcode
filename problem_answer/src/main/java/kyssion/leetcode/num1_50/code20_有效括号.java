package kyssion.leetcode.num1_50;

/**
 * 给定一个只包括 '('，')'，'{'，'}'，'['，']' 的字符串，判断字符串是否有效。
 * <p>
 * 有效字符串需满足：
 * <p>
 * 左括号必须用相同类型的右括号闭合。
 * 左括号必须以正确的顺序闭合。
 * 注意空字符串可被认为是有效字符串。
 * <p>
 * 示例 1:
 * <p>
 * 输入: "()"
 * 输出: true
 * 示例 2:
 * <p>
 * 输入: "()[]{}"
 * 输出: true
 * 示例 3:
 * <p>
 * 输入: "(]"
 * 输出: false
 * 示例 4:
 * <p>
 * 输入: "([)]"
 * 输出: false
 * 示例 5:
 * <p>
 * 输入: "{[]}"
 * 输出: true
 */
public class code20_有效括号 {
    public static void main(String[] args) {
        System.out.println(new code20_有效括号().isValid("([][({)}])"));
    }

    public boolean isValid(String s) {
        if (s == null || s.equals("")) {
            return true;
        }
        char[] chars = s.toCharArray();
        char[] status = new char[chars.length];
        int b = 0;
        for (int a = 0; a < chars.length; a++) {
            if (chars[a] == '(' || chars[a] == '{' || chars[a] == '[') {
                status[b] = chars[a];
                b++;
            } else if (chars[a] == '}') {
                if (b > 0 && status[b - 1] == '{') {
                    b--;
                } else {
                    return false;
                }
            } else if (chars[a] == ')') {
                if (b > 0 && status[b - 1] == '(') {
                    b--;
                } else {
                    return false;
                }
            } else if (chars[a] == ']') {
                if (b > 0 && status[b - 1] == '[') {
                    b--;
                } else {
                    return false;
                }
            }
        }
        return b == 0;
    }
}
