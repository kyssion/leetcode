package kyssion.leetcode.num151_200;

public class code190_颠倒二进制位 {
    public static void main(String[] args) {

    }

    public int reverseBits(int n) {
        int speed = 0;
        int before = n;
        int item = 0;
        while (speed < 32) {
            n = n >> 1;
            item = item << 1 + (before - n);
            before = n;
            speed++;
        }
        return item;
    }
}
