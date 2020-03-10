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

    public List<String> generateParenthesis3(int n) {
        List<String> ans = new ArrayList<>();
        char[] item = new char[n*2];
        getAns2(n,n,ans,item,0);
        return ans;
    }

    // 更好的递归写法
    private void getAns(int left, int right,int all, List<String> ans,char[] item, int length) {
        if(left==right&&left==all){
            ans.add(new String(item));
            return;
        }
        if(left<all){
            item[length] = '(';
            getAns(left+1,right,all,ans,item,length+1);
        }
        if(left>right){
            item[length] = ')';
            getAns(left,right+1,all,ans,item,length+1);
        }
    }

    //TODO 注意余额的问题
    private void getAns2(int left ,int right , List<String> ans,char[] item,int length){
        if(left==right&&right==0){
            ans.add(new String(item));
            return;
        }
        //用了 余额有意思
        if(left>right){
            return;
        }
        if(left>0){
            item[length]= '(';
            getAns2(left-1,right,ans,item,length+1);
        }
        if(right>0){
            item[length] = ')';
            getAns2(left,right-1,ans,item,length+1);
        }
    }
}
