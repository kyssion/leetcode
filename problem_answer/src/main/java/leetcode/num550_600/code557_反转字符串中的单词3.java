package leetcode.num550_600;

public class code557_反转字符串中的单词3 {

    public static void main(String[] args) {
        System.out.println(new code557_反转字符串中的单词3().reverseWords("Let's take LeetCode contest"));
    }

    public String reverseWords(String s) {
        StringBuilder ans = new StringBuilder();
        int before = 0;
        for (int a = 0; a < s.length(); a++) {
            if (s.charAt(a) == ' ') {
                ans.append(new StringBuilder(s.substring(before, a)).reverse()).append(' ');
                before = a + 1;
            }
        }
        ans.append(new StringBuilder(s.substring(before)).reverse());
        return ans.toString();
    }
}
