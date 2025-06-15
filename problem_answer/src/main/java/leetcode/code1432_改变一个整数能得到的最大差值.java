package leetcode;

import java.util.ArrayList;
import java.util.List;

public class code1432_改变一个整数能得到的最大差值 {
    public static void main(String[] args) {
        System.out.println(new code1432_改变一个整数能得到的最大差值().maxDiff(
                555
        ));
    }
    public int maxDiff(int num) {
        int[] res = getNumArr(num);
        int maxNum = 0;
        int minNum = 0;
        for(int i = 0,useMaxNum=-1; i < res.length; i++){
            int maxNow =res[i];
            if(useMaxNum==-1){
                if(maxNow!=9){
                    useMaxNum = maxNow;
                    maxNow = 9;
                }
            }else{
                if(useMaxNum==maxNow){
                    maxNow = 9;
                }
            }
            maxNum =maxNum*10+maxNow;
        }
        if(res[0]==1){
            minNum = 1;
            for(int i=1,useNum=-1; i<res.length; i++){
                int minNow =res[i];
                if(useNum==-1&&minNow>1){
                    useNum = minNow;
                    minNow = 0;
                }else{
                    if(useNum==minNow){
                        minNow = 0;
                    }
                }
                minNum = minNum*10+minNow;
            }
        }else{
            minNum = 1;
            for(int i=1,useNum = res[0]; i<res.length; i++){
                int minNow =res[i];
                if(minNow==useNum){
                    minNow = 1;
                }
                minNum = minNum*10+minNow;
            }
        }
        return maxNum-minNum;
    }
    public int[] getNumArr(int num){
        List<Integer> list = new ArrayList<>();
        while(num!=0){
            list.add(num%10);
            num/=10;
        }
        int[] res = new int[list.size()];
        for(int i=0,j=list.size()-1;i<=j;i++,j--){
            res[i] = list.get(j);
            res[j] = list.get(i);
        }
        return res;
    }
}
