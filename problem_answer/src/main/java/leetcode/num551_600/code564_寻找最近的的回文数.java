package leetcode.num551_600;

import java.util.Arrays;

public class code564_test {

    public static void main(String[] args) {
        System.out.println(new code564_test().nearestPalindromic("999"));
    }
    public String nearestPalindromic(String n) {
        char[] item = n.toCharArray();
        if(item.length==1){
            if(item[0]=='0'){
                return "1";
            }
            return String.valueOf((char) (item[0] - 1));
        }
        if(isB(item)){

        }
        int start = 0;
        int end = item.length-1;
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

    private boolean isB(char[] item) {
        return false;
    }
}
