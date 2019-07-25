package kyssion.leetcode.num300_350;

public class code344_反转字符串 {

    public static void main(String[] args) {
        new code344_反转字符串().reverseString(new char[]{
                'a','b','c'
        });
        new code344_反转字符串().reverseString(new char[]{
                'a','b','c','d'
        });
    }

    public void reverseString(char[] s) {
        for (int a = 0; a < s.length/ 2; a++) {
            char i = s[a];
            s[a] = s[s.length-1-a];
            s[s.length-1-a] = i;
        }
    }
}
