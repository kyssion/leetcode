package leetcode;

import java.util.Arrays;

public class code2094_找出3位偶数 {
    public static void main(String[] args) {
        new code2094_找出3位偶数().findEvenNumbers(new int[]{2,1,3,0});
    }
    public int[] findEvenNumbers(int[] digits) {
        int[] map = new int[10];
        for (int digit : digits) {
            map[digit]++;
        }
        int[] ans = new int[1000];
        int index = 0;
        for(int a=0;a<=8;a+=2){
            if(map[a]==0) {
                continue;
            }
            map[a]--;
            for (int b=0;b<=9;b++){
                if(map[b]==0){
                    continue;
                }
                map[b]--;
                for (int c=1;c<=9;c++){
                    if(map[c]==0){
                        continue;
                    }
                    ans[index++] = c*100+b*10+a;
                }
                map[b]++;
            }
            map[a]++;
        }
        int[] v= new int[index];
        System.arraycopy(ans, 0, v, 0, index);
        Arrays.sort(v);
        return v;
    }
}
