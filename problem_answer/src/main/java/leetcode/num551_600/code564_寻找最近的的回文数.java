package leetcode.num551_600;

import java.util.Arrays;

public class code564_寻找最近的的回文数 {

    public static void main(String[] args) {
        String str = "sssssss";
        addString(str);
        System.out.printf(str);
    }


    public static void addString(String str){
        str=str+"sdfsdf";
    }
    public String nearestPalindromic(String n) {
        char[] item = n.toCharArray();
        int start = 0;
        int end = item.length-1;

        if(isZero(item)){
            item = new char[end];
            Arrays.fill(item, '9');
            return new String(item);
        }
        boolean isSame = true;
        while(start<end){
            if(item[start]!=item[end]){
                item[end] = item[start];
                isSame = false;
            }
            start++;
            end--;
        }

        if(isSame){
            if(start==end){
                if(item[start]=='0'){
                    item[start]='1';
                }else{
                    item[start] = (char) ('0'+(item[start]-'0'-1));
                }
            }else{
                if(item[start]=='0'){
                    item[start]='1';
                }else{
                    item[start] = (char) ('0'+(item[start]-'0'-1));
                }
                item[end] = item[start];
            }
        }

        return new String(item);
    }

    public boolean isZero(char[] item){
        if(item.length==1){
            return false;
        }
        if(item[0]!='1'){
            return false;
        }
        for(int a=1;a<item.length;a++){
            if(item[a]!='0'){
                return false;
            }
        }
        return true;
    }
}
