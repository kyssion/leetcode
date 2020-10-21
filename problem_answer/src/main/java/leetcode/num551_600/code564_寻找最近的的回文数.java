package leetcode.num551_600;

public class code564_寻找最近的的回文数 {

    public static void main(String[] args) {

    }

    static long[] maxItem = new long[]{
            -1,
            9L,
            99L,
            999L,
            9999L,
            99999L,
            999999L,
            9999999L,
            99999999L,
            999999999L,
            9999999999L,
            99999999999L,
            999999999999L,
            9999999999999L,
            99999999999999L,
            999999999999999L,
            9999999999999999L,
            99999999999999999L,
            999999999999999999L,
    };

    /**
     * 信息有一部分命中不到
     * @param n
     * @return
     */
    public String nearestPalindromic(String n) {
        char[] item = n.toCharArray();
        long now = Long.parseLong(n);
        long min = getMin(item);
        long max = getMax(item);
        if(now-min<=max-now){
            return String.valueOf(min);
        }else{
            return String .valueOf(max);
        }
    }

    private long getMin(char[] item) {
        return 100000L;
    }

    private long getMax(char[] item) {
        return 10000L;
    }
}
