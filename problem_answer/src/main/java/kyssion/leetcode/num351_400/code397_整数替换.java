package kyssion.leetcode.num351_400;

public class code397_整数替换 {
    public static void main(String[] args) {
        System.out.println(new code397_整数替换().integerReplacement(100869));
    }


    public int integerReplacement(int n) {
        if(n==0){
            return n;
        }
        int count = 0;
        long m = n;
        while (m != 1) {
            if (m % 2 == 0) {
                m >>= 1;
            } else if (m == 3) {// 3 另外拿出来
                return count + 2;
            } else if ((m & 2) == 2) {// 7 → +1 、 5 → -1
                m += 1;
            } else {
                m -= 1;
            }
            count++;
        }
        return count;
    }
}
