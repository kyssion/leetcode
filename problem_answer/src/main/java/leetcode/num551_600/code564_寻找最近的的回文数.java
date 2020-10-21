package leetcode.num551_600;

public class code564_寻找最近的的回文数 {

    public static void main(String[] args) {
        System.out.println(new code564_寻找最近的的回文数().nearestPalindromic(
                "10"
        ));
    }

    public String nearestPalindromic(String n) {
        char[] item = n.toCharArray();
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
}
