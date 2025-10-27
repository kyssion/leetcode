package data.code2025_10_27;

import java.util.Arrays;

public class code2125_银行中的激光束数量 {
    public static void main(String[] args) {
        System.out.println(new code2125_银行中的激光束数量().numberOfBeams(
                new String[]{
                        "011001","000000","010100","001000"
                }
        ));
    }
    public int numberOfBeams(String[] bank) {
        int[] bankNum = new int[bank.length];
        for(int i = 0; i < bank.length; i++){
            char[] bankChar = bank[i].toCharArray();
            int num = 0;
            for (char c : bankChar) {
                if (c == '1') {
                    num++;
                }
            }
            bankNum[i] = num;
        }
        int ans = 0;int i = 0;int j = 0;
        while(true){
            while(i<bank.length && bankNum[i]==0) {
                i++;
            }
            if(i==bank.length){
                break;
            }
            j=i+1;
            while(j<bank.length && bankNum[j]==0) {
                j++;
            }
            if(j==bank.length){
                break;
            }
            ans = ans + bankNum[i]*bankNum[j];
            i++;
        }
        return ans;
    }
}
