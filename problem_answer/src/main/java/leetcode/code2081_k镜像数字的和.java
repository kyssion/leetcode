package leetcode;

import java.util.ArrayList;
import java.util.List;

public class code2081_k镜像数字的和 {
    public static void main(String[] args) {
        int k = 9;
        int n = 30;
        System.out.println(new code2081_k镜像数字的和().kMirrorV2(
                k,n
        ));
        System.out.println(new code2081_k镜像数字的和().kMirror(
                k,n
        ));
    }

    public long kMirrorV2(int k, int n) {
        int left = 1, count = 0;
        long ans = 0;
        while (count < n) {
            int right = left * 10;
            // op = 0 表示枚举奇数长度回文，op = 1 表示枚举偶数长度回文
            for (int op = 0; op < 2; ++op) {
                // 枚举 i'
                for (int i = left; i < right && count < n; ++i) {
                    long combined = i;
                    int x = (op == 0 ? i / 10 : i);
                    while (x > 0) {
                        combined = combined * 10 + x % 10;
                        x /= 10;
                    }
                    if (isPalindrome(combined, k)) {
                        ++count;
                        ans += combined;
                    }
                }
            }
            left = right;
        }
        return ans;
    }

    public long kMirror(int k, int n) {
        int findTime = 0;
        long sum = 0;
        for(int i=1;i<=9;i++){
            if(isPalindrome(i,k)){
                findTime++;
                sum+=i;
            }
            if(findTime==n){
                return sum;
            }
        }
        for(int i=0;i<9;i++){
            int start = (int) Math.pow(10,i);
            int oStart = start;
            while(oStart<start*10){
                long ans = getOItem(oStart,i+1);
                if(isPalindrome(ans,k)){
                    findTime++;
                    sum+=ans;
                }
                if(findTime==n){
                    return sum;
                }
                oStart++;
            }
            int jStart = start;
            while(jStart<start*10){
                for(int z = 0;z<10;z++){
                    long ans = getJItem(jStart,z,i+1);
                    if(isPalindrome(ans,k)){
                        findTime++;
                        sum+=ans;
                    }
                    if(findTime==n){
                        return sum;
                    }
                }
                jStart++;
            }
        }
        return sum;
    }
    private int[] digit = new int[100];
    private boolean isPalindrome(long x, int k) {
        int length = -1;
        while (x > 0) {
            ++length;
            digit[length] = (int) (x % k);
            x /= k;
        }
        for (int i = 0, j = length; i < j; ++i, --j) {
            if (digit[i] != digit[j]) {
                return false;
            }
        }
        return true;
    }

    public long getJItem(long base,int zNum,int numLength){
        long next = reviewNum(base);
        long pow = (long)Math.pow(10,numLength+1);
       return base *pow+zNum*pow/10+next;
    }

    public long getOItem(long base, int numLength){
        long next = reviewNum(base);
        return base *(int)Math.pow(10,numLength)+next;
    }

    public long reviewNum(long base){
        long ans =0;
        while(base!=0){
            ans =ans*10+base%10;
            base=base/10;
        }
        return ans;
    }
}
