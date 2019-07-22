package kyssion.leetcode.num300_350;

public class code326_3的幂次方 {
    public static void main(String[] args) {
        System.out.println(new code326_3的幂次方().isPowerOfThree(0));
    }

    public boolean isPowerOfThree(int n) {
        if(n==0){
            return false;
        }
        while (n > 1) {
            int a = n / 3;
            if (a * 3 != n) {
                return false;
            }
            n = n / 3;
        }
        return true;
    }

    /**
     * 仙的解法
     * @param n
     * @return
     */
    public boolean isPowerOfThree2(int n) {
        return n > 0 && 1162261467 % n == 0;
    }

}
