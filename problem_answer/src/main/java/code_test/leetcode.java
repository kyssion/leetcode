package code_test;

import java.util.ArrayList;
import java.util.List;

public class leetcode {

    public static void main(String[] args) {
        System.out.println(new leetcode().jump(new int[]{
                2, 3, 1, 1, 4, 3, 4, 5, 4, 3, 2, 1, 2, 3, 4, 3, 2, 2, 2, 3, 4, 5, 6
        }));
        System.out.println(new leetcode().jump(new int[]{
                2, 3, 0, 1, 4
        }));
        System.out.println(new leetcode().jump(new int[]{
                2, 1
        }));
        System.out.println(new leetcode().jump(new int[]{
                0
        }));
    }

    public int jump(int[] nums) {
        int end = 0, path = 0,start = 0,max=0;
        while(start<nums.length&&end<nums.length-1){
            path++;
            while(start<=end)
                max = Math.max(start+nums[start++],max);
            end=max;
        }
        return path;
    }

    public int lengthOfLongestSubstring(String s) {
        int[] map = new int[1024];
        char[] item = s.toCharArray();
        int length = 0, start = 0;
        for (int a = 0; a < item.length; a++) {
            if (map[item[a]] != 0) {
                start = Math.max(start, map[item[a]]);
            }
            length = Math.max(a - start + 1, length);
            map[item[a]] = a + 1;
        }
        return length;
    }

    class Solution {
    }

    public List<String> generateParenthesis(int n) {
        char[] item = new char[n * 2];
        List<String> ans = new ArrayList<>();
        generateParenthesis(n, n, 0, item, ans);
        return ans;
    }

    private void generateParenthesis(int left, int right, int index, char[] item, List<String> ans) {
        if (left == 0 && right == 0) {
            ans.add(new String(item));
            return;
        }
        if (left > 0) {
            item[index] = '(';
            generateParenthesis(left - 1, right, index + 1, item, ans);
        }

        if (left < right) {
            item[index] = ')';
            generateParenthesis(left, right - 1, index + 1, item, ans);
        }
    }
}
