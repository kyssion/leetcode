package leetcode;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class code440_字典序的第K小数字 {

    public int maxDifference(String s) {
        int[] map = new int[26];
        for(int a=0;a<s.length();a++){
            map[s.charAt(a)-'a']++;
        }
        int j = 0;
        int o = Integer.MAX_VALUE;
        for(int a=0;a<26;a++){
            if(map[a]==0){
                continue;
            }
            if(map[a]%2==0){
                o=Math.min(map[a],o);
            }else{
                j=Math.max(map[a],j);
            }
        }
        return j-o;
    }
    public static void main(String[] args) {
        int item = new code440_字典序的第K小数字().findKthNumber(1000, 99);
        System.out.println(item);
        System.out.println(new code440_字典序的第K小数字().maxDifference("tzt"));
    }

    // todo 这个其实可以通过字典树ac掉， 我也是真的牛逼，我用了自己的方法解决了。

    // 数学方法 AC
    public int findKthNumber(int n, int k) {
        int[] numsArr = createNumArr(n);
        int numsIndex = 0;
        int[] step = new int[]{1, 11, 111, 1111, 11111, 111111, 1111111, 11111111, 111111111, 1111111111};
        int[] numsStep = getNumStep(numsArr, step);
        int index=1;
        int tryNum = 1;
        boolean isFirst = true;
        int length = numsArr.length;
        int ans = 0;
        int beforeStatus = 0; // 0 小于 ， 1 等于 2 大于
        while(true){
            if(index == k){
                ans= ans*10+tryNum;
                break;
            }
            if(isFirst){
                int idNow = numsArr[numsIndex];
                int nextStep = tryNum ==idNow?numsStep[numsIndex]:tryNum<idNow?step[length-1-numsIndex]:step[length-2-numsIndex];
                if(nextStep+index<k){
                    index = index+nextStep;
                    tryNum++;
                }else if(nextStep+index == k){
                    index = k;
                    tryNum++;
                }else{
                    index++;
                    ans = ans*10+tryNum;
                    beforeStatus = tryNum == numsArr[numsIndex]?1:tryNum >numsArr[numsIndex]?2:0;
                    tryNum=0;
                    numsIndex++;
                    if(beforeStatus==2){
                        numsIndex++;
                    }
                    isFirst = false;
                }
            }else{
                if(beforeStatus==0){
                    int nextStep = step[length-1-numsIndex];
                    if(nextStep+index<k){
                        index = index+nextStep;
                        tryNum++;
                    }else if(nextStep+index == k){
                        index = k;
                        tryNum++;
                    }else{
                        ans = ans*10+tryNum;
                        index++;
                        numsIndex++;
                        tryNum=0;
                    }
                }else if(beforeStatus==1){
                    int idNow = numsArr[numsIndex];
                    int nextStep = tryNum ==idNow?numsStep[numsIndex]:tryNum<idNow?step[length-1-numsIndex]:step[length-2-numsIndex];
                    if(tryNum>idNow){
                        beforeStatus = 2;
                        numsIndex++;
                    }
                    if(tryNum<idNow){
                        beforeStatus=0;
                    }
                    if(nextStep+index<k){
                        index = index+nextStep;
                        tryNum++;
                    }else if(nextStep+index == k){
                        index = k;
                        tryNum++;
                    }else{
                        ans = ans*10+tryNum;
                        index++;
                        numsIndex++;
                        tryNum=0;
                    }
                }else{
                    int nextStep = step[length-1-numsIndex];
                    if(nextStep+index<k){
                        index = index+nextStep;
                        tryNum++;
                    }else if(nextStep+index == k){
                        index = k;
                        tryNum++;
                    }else{
                        ans = ans*10+tryNum;
                        index++;
                        numsIndex++;
                        tryNum=0;
                    }
                }
            }
        }
        return ans;
    }
    // 1 2 3 4 5 6
    // 11 11 11 11 11 1 7

    private int[] getNumStep(int[] numArr, int[] step) {
        int[] numStep = new int[numArr.length];
        getNStep(1, numArr, step, numStep);
        for(int i=1;i<numStep.length;i++){
            numStep[i-1]=numStep[i];
        }
        numStep[numStep.length-1]=1;
        return numStep;
    }

    // 5 1+ 11 + (1+4)
    public int getNStep(int index, int[] numArr, int[] step, int[] numStep) {
        if(index == numArr.length){
            return 1;
        }
        if (index == numArr.length - 1) {
            numStep[index] = numArr[index] + 2;
            return numStep[index];
        }
        int ans = 0;
        int stepNum = step[numArr.length - index - 1];
        // 小于
        for (int i = 0; i < numArr[index]; i++) {
            ans = ans + stepNum;
        }
        // 等于
        ans = ans + getNStep(index + 1, numArr, step, numStep)+1;
        // 大于
        stepNum = stepNum/10;
        for(int i=numArr[index]+1;i<=9;i++){
            ans = ans+stepNum;
        }
        numStep[index] = ans;
        return numStep[index];
    }

    public int[] createNumArr(int n) {
        int[] indexArr = new int[20];
        int index = 0;
        while (n > 0) {
            indexArr[index++] = n % 10;
            n = n / 10;
        }
        int[] ans = new int[index];
        for (int i = 0, j = index - 1; i < index && j >= 0; i++, j--) {
            ans[i] = indexArr[j];
        }
        return ans;
    }

    // 循环解不了 下次看见 10……9次方这种数据的话 直接考虑logN复杂度的算法
    public int findKthNumberV2(int n, int k) {
        int time = 1;
        int item = 1;
        while (true) {
            if (item <= n) {
                if (time == k) {
                    break;
                }
                item = item * 10;
                time++;
            } else {
                item = item / 10 + 1;
                while (item % 10 == 0) {
                    item = item / 10;
                }
            }
        }
        return item;
    }
}
