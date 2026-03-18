package data.code2026;

public class code1758_生成交替二进制字符串的最少操作数 {
    public int minOperations(String s) {
        char[] item = s.toCharArray();
        int start0 = 0;int start1 = 1;
        int step0 = 0;int step1 = 0;
        for (char c : item) {
            int now = c - '0';
            if (now != start0) {
                step0++;
            }
            if (now != start1) {
                step1++;
            }
            start0 = review(start0);
            start1 = review(start1);
        }
        return Math.min(step0,step1);
    }

    public int review(int i){
        return i ==0?1: 0;
    }
}
