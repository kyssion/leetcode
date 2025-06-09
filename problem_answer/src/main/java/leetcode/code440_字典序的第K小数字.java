package leetcode;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class code440_字典序的第K小数字 {
    public static void main(String[] args) {
        System.out.println(new code440_字典序的第K小数字().findKthNumber(
                111,111
        ));
    }
    int[] step = new int[]{1,11,111,1111,11111,111111,1111111,11111111,111111111,1111111111};
    int ansNum = 0;
    int index = 0;
    public int findKthNumber(int n, int k) {
        List<Integer> indexArr = getIndexArr(n);
        int numIndex = 0;
        for(int i = 0; i < indexArr.get(numIndex); i++){
            if(index+(step[indexArr.size()-numIndex-1])>=k){

            }else{
                index= index+step[indexArr.size()-numIndex-1];
            }
        }

        return ansNum;
    }
    public List<Integer> getIndexArr(int n){
        List<Integer> list = new ArrayList<>();
        while(n>0){
            list.add(n%10);
            n=n/10;
        }
        Collections.reverse(list);
        return list;
    }
    public int getMaxStep(int n){
        int ans = 1;
        while(n>0){
            ans=ans*10+1;
            n--;
        }
        return ans/10;
    }
}
