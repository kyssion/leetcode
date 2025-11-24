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

    public int countOperations(int num1, int num2) {
        int ans = 0;
        if(num1<num2){
            int i = num1;
            num1= num2;
            num2 = i;
        }
        while(num1!=0){
            ans = ans + num1/num2;
            int newNum2 = num1%num2;
            num1 = num2;
            num2 = newNum2;
        }
        return ans;
    }
}
