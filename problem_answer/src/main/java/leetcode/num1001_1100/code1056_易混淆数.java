package leetcode.num1001_1100;

public class code1056_易混淆数 {
    public boolean confusingNumber(int n) {
        int now = 0;
        int before = n;
        while (n > 0) {
            int temp = n % 10;
            if (temp == 2 || temp == 3 || temp == 4 || temp == 5 || temp == 7) {
                return false;
            }
            n /= 10;
            if (temp==0){
                now = now * 10;
            }
            if (temp==1){
                now = now * 10+1;
            }
            if (temp==9){
                now = now * 10+6;
            }
            if (temp==8){
                now = now * 10+8;
            }
            if (temp==6){
                now = now * 10+9;
            }
        }
        return now != before;
    }
}
