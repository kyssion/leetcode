package OI_Study;

public class Test {
    public static void main(String[] args) {
        int m = 0b11010010;
        int s = m;
        while (s > 0) {
            // s 是 m 的一个非空子集
            s = (s - 1) & m;
            System.out.println(Integer.toBinaryString(s));
        }
    }
}
