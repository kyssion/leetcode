package leetcode.num251_300;

public class code267_栅栏涂色 {
    public int numWays(int n, int k) {
        if (n == 0 || k == 0) {
            return 0;
        }
        if (n == 1) {
            return k;
        }
        if (n == 2) {
            return 4;
        }
        int one = 2;
        int two = 4;
        for (int a=2;a<n;a++){
            int now = (k-1)*one + (k-1)*two;
            one = two;
            two = now;
        }
        return two;
    }
}
