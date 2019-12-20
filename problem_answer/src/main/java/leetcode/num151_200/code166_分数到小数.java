package leetcode.num151_200;

import java.util.HashMap;
import java.util.Map;

public class code166_分数到小数 {

    /**
     * 这提没有做出来,因为有Integer.MIN这种数据在,通过不了
     * @param args
     */
    public static void main(String[] args) {
        System.out.println(new code166_分数到小数().fractionToDecimal(-1
                ,-2147483648));
    }

    public String fractionToDecimal(int numerator, int denominator) {
        String before = "";
        if(numerator<0&&denominator>0||numerator>0&&denominator<0){
            before="-";
        }
        numerator = Math.abs(numerator);
        denominator =Math.abs(denominator);
        if (numerator == denominator) {
            return "1";
        } else if (numerator > denominator) {
            int next = numerator % denominator;
            int index = numerator / denominator;
            String nextString = ans(next, denominator);
            return before + index + (nextString.length() > 0 ? "." + nextString : "");
        }else{
            String nextString = ans(numerator, denominator);
            return before + 0 + (nextString.length() > 0 ? "." + nextString : "");
        }
    }

    private String ans(int numerator,int denominator){
        Map<Integer,Integer> indexMap = new HashMap<>();
        StringBuilder nextString = new StringBuilder();
        int nowIndex=0;
        indexMap.put(numerator,nowIndex++);
        while(numerator!=0){
            int base=numerator*10;
            if(base<denominator){
                indexMap.put(numerator,nowIndex);
                nowIndex++;
                nextString.append("0");
                continue;
            }
            nextString.append(base/denominator);
            numerator = base%denominator;
            if(indexMap.containsKey(numerator)){
                int itemIndex = indexMap.get(numerator);
                StringBuilder newString = new StringBuilder();
                newString.append(nextString,0,itemIndex).append("(").append(nextString,itemIndex,nextString.length()).append(")");
                nextString= newString;
                break;
            }
        }
        return nextString.toString();
    }
}
