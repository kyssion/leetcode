package leetcode;

/**
 * 反转整数
 *给定一个 32 位有符号整数，将整数中的数字进行反转。
 *
 * 示例 1:
 *
 * 输入: 123
 * 输出: 321
 *  示例 2:
 *
 * 输入: -123
 * 输出: -321
 * 示例 3:
 *
 * 输入: 120
 * 输出: 21
 * 注意:
 *
 * 假设我们的环境只能存储 32 位有符号整数，其数值范围是 [−231,  231 − 1]。根据这个假设，如果反转后的整数溢出，则返回 0。
 */
public class Code7 {
    public static void main(String[] args) {
        System.out.println(new Code7().reverse(-2147483412));
    }
    public int reverse(int x) {
        String s = String.valueOf(x);
        if (x>=0){
            s="+"+s;
        }
        char c[] = s.toCharArray();
        char c2[] = new char[c.length];
        for (int a=1;a<c.length;a++){
            c2[c.length-a]=c[a];
        }
        c2[0]=c[0];
        if (c2.length-1>=10){// 不必考虑2的31次方-1的情况应为肯定取不到
            for (int a=1,b=0;a<c2.length;a++,b++){
                if(b>=10||c2[a]>MAXVULE[b]){
                    return 0;
                }else if (c2[a]<MAXVULE[b]){
                    break;
                }else{
                    continue;
                }
            }
        }
        return Integer.valueOf(new String(c2));
    }
    static char[] MAXVULE = new char[]{'2','1','4','7','4','8','3','6','4','8'};
    public int reverse2(int x) {
        String s = String.valueOf(x);
        if (x>=0){
            s="+"+s;
        }
        char c[] = s.toCharArray();
        char c2[] = new char[c.length];
        for (int a=1;a<c.length;a++){
            c2[c.length-a]=c[a];
        }
        c2[0]=c[0];
        try {
            return Integer.valueOf(new String(c2));
        }catch (Exception e){
            return 0;
        }
    }

    public int reverse3(int x) {
        boolean negative = x < 0;
        if (negative) x = -x;
        long r = 0;
        while (x>0) {
            r = r * 10 + x % 10;
            x /= 10;
        }
        if (negative) r = -r;
        if (r > Integer.MAX_VALUE || r < Integer.MIN_VALUE) return 0;
        return (int)r;
    }
}
