package kyssion.leetcode.num201_250;

public class code201_数字范围按位与 {
    public static void main(String[] args) {
        System.out.println(new code201_数字范围按位与().rangeBitwiseAnd(5,
                7));
    }

    public int rangeBitwiseAnd(int m, int n) {
        if (m == 0) {
            return 0;
        }
        if (m == 1) {
            return n > 1 ? 0 : 1;
        }
        int item = 0;
        int base = 0;
        while (m != 0) {
            item = (item << 1) + 1;
            m = m >> 1;
            base = base == 0 ? 1 : base << 1;
        }
        int mix = n & item;
        if (mix > (item >> 1) && mix < item) {
            return base;
        } else {
            return 0;
        }
    }
}
