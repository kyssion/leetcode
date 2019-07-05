package kyssion.leetcode.num1_50;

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
public class code3_无重复字符的最长子串 {
    public static void main(String[] args) {
        System.out.println(new code3_无重复字符的最长子串().lengthOfLongestSubstring(""));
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
        int length =0;
        int iLength=0;
        for (int a=0;a<chars.length;a++){
            initArr(map);
            for (int b=a;b<chars.length;b++){
                System.out.println(chars[a]-'a');
                if(map[chars[a]-'a']!=0){
                    length = Math.max(length,iLength);
                    iLength=0;
                    break;
                }else{
                    map[chars[a]-'0']=1;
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
}
