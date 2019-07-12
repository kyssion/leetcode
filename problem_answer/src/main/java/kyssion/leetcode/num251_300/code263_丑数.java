package kyssion.leetcode.num251_300;

public class code263_丑数 {
    public static void main(String[] args) {
        System.out.println(new code263_丑数().isUgly(14));
    }
    public boolean isUgly(int num) {
        if(num==0){
            return true;
        }
        while (num != 1) {
            if (num % 2 == 0) {
                num /= 2;
            } else if (num % 3 == 0) {
                num /= 3;
            } else if (num % 5 == 0) {
                num /= 5;
            } else {
                return false;
            }
        }
        return true;
    }
}
