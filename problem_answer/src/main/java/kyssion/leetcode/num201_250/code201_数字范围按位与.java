package kyssion.leetcode.num201_250;

public class code201_数字范围按位与 {
    public static void main(String[] args) {
        System.out.println(new code201_数字范围按位与().rangeBitwiseAnd(2,
                6));
    }

    public int rangeBitwiseAnd(int m, int n) {
        int oldn = n;
        int oldm = m;
        int item = 0;
        int index = 1;
        int next = 0;
        while (m != 0) {
            int i = m & 1;
            int j = n & 1;
            if (i != 0 && j != 0) {
                int base = next | oldm;
                if (base >= oldn) {
                    item += index;
                }
            }
            next = (next << 1) + 1;
            index = index << 1;
            m = m >> 1;
            n = n >> 1;
        }
        return item;
    }


    public int rangeBitwiseAnd2(int m, int n) {
        while (m < n) {
            n = n & (n - 1);
        }
        return n;
    }
}
