package data.code2026;

import java.util.Arrays;

public class code1680_链接连续的二进制数字 {
    public int concatenatedBinary(int n) {
        int MOD = 1000000007;
        int now =0;
        for (int i = 1;i<=n;i++){
            int step = getStep(i);
            while(step!=0){
                now = (now<<1)%MOD;
                step--;
            }
            now = (now+i)%MOD;
        }
        return now;
    }
    public int getStep(int i ){
        int step = 0;
        while(i!=0){
            i = i>>1;
            step++;
        }
        return step;
    }
    public int minPartitions(String n) {
        char[] chars = n.toCharArray();
        char max = '0';
        for (char c : chars) {
            max = max >= c ? max : c;
        }
        return max - '0';
    }


    public int concatenatedBinaryV2(int n) {
        int MOD = 1000000007;
        long result = 0;
        int bitLLength = 0;
        for (int i = 1; i <= n; i++) {
            if ((i & (i - 1)) == 0) {
                bitLLength++;
            }
            result = ((result << bitLLength) + i) % MOD;
        }
        return (int) result;
    }

}
