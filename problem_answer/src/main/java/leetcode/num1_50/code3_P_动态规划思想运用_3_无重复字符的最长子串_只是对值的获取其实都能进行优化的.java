package leetcode.num1_50;

import java.util.Arrays;

/**
 * 给定一个字符串，请你找出其中不含有重复字符的 最长子串 的长度。
 * <p>
 * 示例 1:
 * <p>
 * 输入: "abcabcbb"
 * 输出: 3
 * 解释: 因为无重复字符的最长子串是 "abc"，所以其长度为 3。
 * 示例 2:
 * <p>
 * 输入: "bbbbb"
 * 输出: 1
 * 解释: 因为无重复字符的最长子串是 "b"，所以其长度为 1。
 * 示例 3:
 * <p>
 * 输入: "pwwkew"
 * 输出: 3
 * 解释: 因为无重复字符的最长子串是 "wke"，所以其长度为 3。
 * 请注意，你的答案必须是 子串 的长度，"pwke" 是一个子序列，不是子串。
 */

//TODO 考虑到关键点,重复的位置
public class code3_P_动态规划思想运用_3_无重复字符的最长子串_只是对值的获取其实都能进行优化的 {
    public static void main(String[] args) {
        System.out.println(new code3_P_动态规划思想运用_3_无重复字符的最长子串_只是对值的获取其实都能进行优化的().lengthOfLongestSubstringV4("abcabcbb"));
    }

    /**
     * 简单暴力方法----
     * 本质上其实是双指针 ,  维护一个可变的双变量来维护左右
     *
     * @param s
     * @return
     */
    public int lengthOfLongestSubstring(String s) {
        char[] chars = s.toCharArray();
        int[] map = new int[26];
        int length = 0;
        int iLength = 0;
        for (int a = 0; a < chars.length; a++) {
            initArr(map);
            for (int b = a; b < chars.length; b++) {
                if (map[chars[a] - 'a'] != 0) {
                    length = Math.max(length, iLength);
                    iLength = 0;
                    break;
                } else {
                    map[chars[a] - '0'] = 1;
                    iLength++;
                }
            }
        }
        return length;
    }

    public void initArr(int[] arr) {
        for (int index : arr) {
            index = 0;
        }
    }

    /**
     * 优化思路, 这道题目其实限制了只有一个数字,所以只需要知道之前重复数字的位置就行了
     *
     * @param s
     * @return
     */
    public int lengthOfLongestSubstring2(String s) {
        int[] res = new int[256];
        int max = 0;
        int flag = -1;
        Arrays.fill(res, -1);
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (res[c] != -1) {
                flag = Math.max(flag, res[c]);
            }
            res[c] = i;
            max = Math.max(max, i - flag);
        }
        return max;
    }

    /**
     * 动态规划
     *
     * @param s
     * @return
     */
    public int lengthOfLongestSubstring3(String s) {
        int n = s.length(), ans = 0;
        int[] index = new int[128]; // current index of character
        // try to extend the range [i, j]
        for (int j = 0, i = 0; j < n; j++) {
            i = Math.max(index[s.charAt(j)], i);
            ans = Math.max(ans, j - i + 1);
            index[s.charAt(j)] = j + 1;
        }
        return ans;
    }

    /**
     * 双指针
     *
     * @param s
     * @return
     */
    public int lengthOfLongestSubstring4(String s) {
        int[] map = new int[1000];
        int length = 0;
        int start = 0;
        int end = 0;
        char[] item = s.toCharArray();
        while (end < item.length) {
            if (map[item[end]] == 0) {
                map[item[end]]++;
                end++;
                length = Math.max(end - start, length);
            } else {
                map[item[start]]--;
                start++;
            }
        }
        return Math.max(end - start, length);
    }


    public int lengthOfLongestSubstringV3(String s) {
        int[] indexArr = new int[256];
        int maxlength = 0;
        for (int i = 0, j = -1; i < s.length(); i++) {
            j = Math.max(indexArr[s.charAt(i)] - 1, j);
            indexArr[s.charAt(i)] = i + 1;
            maxlength = Math.max(maxlength, i - j);
        }
        return maxlength;
    }


    public int lengthOfLongestSubstringV4(String s) {
        int[] charMap = new int[255];
        int start = 0, length = 0;
        for (int a = 0; a < s.length(); a++) {
            int beforeIndex = charMap[s.charAt(a)] - 1;
            start = beforeIndex >= start ? beforeIndex + 1 : start;
            charMap[s.charAt(a)] = a + 1;
            length = Math.max(a - start + 1, length);
        }
        return length;
    }
}
