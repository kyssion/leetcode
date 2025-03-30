package leetcode.code2278;

public class _字母在字符串中的百分比 {
    public int percentageLetter(String s, char letter) {
        int ans = 0;
        for(int i = 0; i < s.length(); i++) {
            if(s.charAt(i) == letter) {
                ans++;
            }
        }
        return ans*100 / s.length();
    }
}
