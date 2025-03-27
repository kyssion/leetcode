package leetcode;

public class code2716_最小化字符串长度 {
    public static void main(String[] args) {

    }
    // 2进制当map
    public int minimizedStringLengthV2(String s) {
        int set=0;
        for (int i = 0; i < s.length(); i++) {
            set|=1<<(s.charAt(i)-'a');
        }
        return Integer.bitCount(set);
    }
    public int minimizedStringLength(String s) {
        boolean[] map = new boolean[26];
        for(int i = 0; i < s.length(); i++) {
            map[s.charAt(i) - 'a'] = true;
        }
        int ans = 0;
        for(int i = 0; i < map.length; i++) {
            if(map[i]) {
                ans++;
            }
        }
        return ans;
    }
}
