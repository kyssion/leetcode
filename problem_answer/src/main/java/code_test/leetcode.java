package code_test;

import java.util.HashMap;
import java.util.Map;

public class leetcode {

    public static void main(String[] args) {
        System.out.println(new leetcode().fractionToDecimal(-1
                ,-2147483648));
    }

    /**
     * [5,4,8,11,null,13,4,7,2,null,null,5,1]
     *                       5
     *              4                8
     *          11       p        13          4
     *     7      2    跑  跑    5     1
     */


    public boolean canConstruct(String ransomNote, String magazine) {
        int[] map = new int[1000];
        for(int a=0;a<magazine.length();a++){
            map[magazine.charAt(a)]++;
        }
        int[] map2 = new int[1000];
        for (int a=0;a<ransomNote.length();a++){
            map2[ransomNote.charAt(a)]++;
        }
        for (int a=0;a<map2.length;a++){
            if(map2[a]!=0){
                int i2 = map2[a];
                int i1 = map[a];
                if(i2>i1){
                    return false;
                }
            }
        }
        return true;
    }



    public String fractionToDecimal(int numerator, int denominator) {
        String f = "";
        long one = numerator;
        long two = denominator;
        if(one<0&&two>0||one>0&&two<0){
            f="-";
            one = Math.abs(one);
            two = Math.abs(two);
        }
        if(one==0){
            return "0";
        }
        StringBuilder before = new StringBuilder();
        Map<Long,Integer> map = new HashMap<>();
        long title = one/two;
        long start = one%two;
        int ru = -1;
        while(start!=0){
            long next = start*10;
            if(map.containsKey(next)){
                ru = map.get(next);
                break;
            }
            map.put(next,before.length());
            before.append(next/two);
            start = next%two;
        }
        String ans = ""+title;
        if(ru!=-1){
            String b = before.substring(0,ru);
            String next = before.substring(ru);
            ans=ans+'.'+b+"("+next+")";
        }else{
            if(before.length()>0){
                ans= ans+"."+before.toString();
            }
        }
        return f+ans;
    }

}
