package kyssion.leetcode;

/**
 * 实现 strStr() 函数。
 * <p>
 * 给定一个 haystack 字符串和一个 needle 字符串，在 haystack 字符串中找出 needle 字符串出现的第一个位置 (从0开始)。如果不存在，则返回  -1。
 * <p>
 * 示例 1:
 * <p>
 * 输入: haystack = "hello", needle = "ll"
 * 输出: 2
 * 示例 2:
 * <p>
 * 输入: haystack = "aaaaa", needle = "bba"
 * 输出: -1
 * 说明:
 * <p>
 * 当 needle 是空字符串时，我们应当返回什么值呢？这是一个在面试中很好的问题。
 * <p>
 * 对于本题而言，当 needle 是空字符串时我们应当返回 0 。这与C语言的 strstr() 以及 Java的 indexOf() 定义相符。
 */
public class code28_实现strStr {
    public static void main(String[] args) {

    }

    /**
     * 双重for循环来找到对应的数字
     * @param haystack
     * @param needle
     * @return
     */
    public int strStr(String haystack, String needle) {
        if (needle == null || needle.equals("")) {
            return 0;
        }
        char needleStart = needle.charAt(0);
        for (int a = 0; a < haystack.length(); a++) {
            if (haystack.charAt(a) == needleStart) {
                if(haystack.length()-a<needle.length()){
                    return -1;
                }
                boolean isSim = true;
                for (int b=0;b<needle.length();b++){
                    if(haystack.charAt(a+b)!=needle.charAt(b)){
                        isSim=false;
                        break;
                    }
                }
                if(isSim){
                    return a;
                }
            }
        }
        "".indexOf("2");
        return -1;
    }

}
