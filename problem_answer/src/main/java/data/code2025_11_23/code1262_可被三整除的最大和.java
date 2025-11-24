package data.code2025_11_23;

public class code1262_可被三整除的最大和 {
    public static void main(String[] args) {
        System.out.println(new code1262_可被三整除的最大和().maxSumDivThree(
                new int[]{5,2,2,2}
        ));
    }
    public int maxSumDivThree(int[] nums) {
        int all = 0;
        int one = 0; // 余1
        int two = 0; // 余2
        int oneMin1 = 999999999;
        int oneMin2 = 999999999;
        int twoMin1 =999999999;
        int twoMin2 = 999999999;
        for (int num1 : nums) {
            int num = num1;
            if (num1 % 3 == 1) {
                one++;
                if(oneMin1>num){
                    int p =  oneMin1;
                    oneMin1 = num;
                    num = p;
                }
                if(oneMin2>num){
                    int p =  oneMin2;
                    oneMin2 = num;
                    num = p;
                }
            }
            if (num1 % 3 == 2) {
                two++;
                if(twoMin1>num){
                    int p =  twoMin1;
                    twoMin1 = num;
                    num = p;
                }
                if(twoMin2>num){
                    int p =  twoMin2;
                    twoMin2 = num;
                    num = p;
                }
            }
            all += num1;
        }
        if(one == two || Math.abs(one-two)%3==0){
            return all;
        }
        if(one>two){
            int i = (one-two)%3;
            if(i==1){
                return all - Math.min(oneMin1,twoMin1+twoMin2);
            }else{
                return all - Math.min(oneMin1+oneMin2,twoMin1);
            }
        }else{
            int i = (two-one)%3;
            if(i==1){
                return all - Math.min(twoMin1,oneMin1+oneMin2);
            }else{
                return all - Math.min(twoMin1+twoMin2,oneMin1);
            }
        }
    }
}
