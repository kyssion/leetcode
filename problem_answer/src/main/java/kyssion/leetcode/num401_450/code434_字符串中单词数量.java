package kyssion.leetcode.num401_450;

public class code434_字符串中单词数量 {
    public static void main(String[] args) {
        System.out.println(new code434_字符串中单词数量().countSegments(""));
    }
    public int countSegments(String s) {
        char[] item = s.toCharArray();
        boolean noChar = true;
        int number = 0;
        for(char a: item){
            if(a!=' '){
                if(noChar){
                    number++;
                    noChar=false;
                }
            }else{
                noChar = true;
            }
        }
        return number;
    }
}
