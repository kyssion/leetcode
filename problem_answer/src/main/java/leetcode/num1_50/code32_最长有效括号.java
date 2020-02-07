package leetcode.num1_50;

import java.util.Deque;
import java.util.LinkedList;

/**
 * 给定一个只包含 '(' 和 ')' 的字符串，找出最长的包含有效括号的子串的长度。
 * <p>
 * 示例 1:
 * <p>
 * 输入: "(()"
 * 输出: 2
 * 解释: 最长有效括号子串为 "()"
 * 示例 2:
 * <p>
 * 输入: ")()())"
 * 输出: 4
 * 解释: 最长有效括号子串为 "()()"
 */


//TODO 双重for 思路很好
public class code32_最长有效括号 {
    public static void main(String[] args) {
        System.out.println(
                new code32_最长有效括号().longestValidParentheses("()(()"));
    }

    /**
     * 方法1 消除法 这个不说了
     *
     * @param s
     * @return
     */
    public int longestValidParentheses(String s) {
        char[] item = s.toCharArray();
        int sped = 0;
        int[] befIndex = new int[item.length];
        for (int a = 0; a < item.length; a++) {
            if (item[a] == '(') {
                befIndex[sped] = a;
                sped++;
                continue;
            }
            if (sped > 0) {
                item[befIndex[sped - 1]] = item[a] = '*';
                sped--;
            } else {
                sped = 0;
            }
        }
        int maxResult = 0;
        int result = 0;
        for (int a = 0; a < item.length; a++) {
            if (item[a] == '*') {
                result++;
            } else {
                maxResult = Math.max(maxResult, result);
                result = 0;
            }
        }
        return Math.max(maxResult, result);
    }

    /**
     * 方法2
     * 好想法啊,第一个for循环能解决所有(数量大于)数量的完美匹配,比如(((()()
     * 第二for循环解决所有)大于( 的完美匹配 比如 ()())))))
     * 这种括号一共就只有这两种情况
     * (() 其实就是 ()) 倒过来的样子,思维要灵活啊
     *
     * TODO 思维的过程是这样的 发现只要关注 左侧>=右侧的时候 判断)的数量就行了
     * TODO 但是有一个特殊的数据过不去 ()(()
     * TODO 如何处理呢 只关注完美匹配 但是((()() 这种情况下永远也不会成功 , 发现这个万一正着和泛着是一样的,所以就到这来一遍 , 还是感觉 ,  正反可以互不的
     *
     * @param s
     * @return
     */
    public int longestValidParentheses2(String s) {
        int left = 0, right = 0;
        int result = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '(') {
                left++;
            } else {
                right++;
            }
            if (left == right) {
                result = Math.max(result, left * 2);
            }
            if (right > left) {
                left = right = 0;
            }

        }
        left = right = 0;
        for (int i = s.length() - 1; i >= 0; i--) {
            if (s.charAt(i) == '(') {
                left++;
            } else {
                right++;
            }
            if (left == right) {
                result = Math.max(result, left * 2);
            }
            if (right < left) {
                left = right = 0;
            }

        }
        return result;
    }


    /**
     * 最后一种动态规划 ,规划表达式
     * dp[i]=dp[i-1]+2+dp[i-dp[i-1]+2]
     * 如果dp[i]的值是4 表面之前的4个都是
     * @param s
     * @return
     */

    public int longestValidParentheses3(String s) {
        char[] item = s.toCharArray();
        int[] dp = new int[item.length + 1];
        dp[0] = 0;
        int num = 0;
        int ans = 0;
        for (int a = 0; a < item.length; a++) {
            if (item[a] == '(') {
                num++;
                continue;
            }
            if (num > 0) {
                num--;
                dp[a] = dp[a - 1] + 2;
            }
            if (a > dp[a]) {
                dp[a] += dp[a - dp[a]];
            }
            ans = Math.max(dp[a], ans);
        }
        return ans;
    }

    /**
     * TODO 这个思路其实也很好 , 写成这种方式是看见一个关键点 , 如果栈中存在一个(或者下标 那么就表示从这个( 到右边全部都被完美匹配到了
     *
     * @param s
     * @return
     */
    public int longestValidParentheses4(String s){
        Deque<Integer> dp = new LinkedList<>();
        char[] item = s.toCharArray();
        int max = Integer.MIN_VALUE;
        for (int a=0;a<item.length;a++){
            if(item[a]=='('){
                dp.push(a);
            }else{
                dp.pop();
                if(dp.isEmpty()){
                    dp.push(a);
                    continue;
                }
                max = Math.max(max,a-dp.peek());
            }
        }
        return max;
    }
}
