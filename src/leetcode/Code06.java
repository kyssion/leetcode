package leetcode;

import java.util.Arrays;

public class Code06 {
    public static void main(String[] args) {
        System.out.println(new Code06().convert("A",1));
    }
    public String convert(String s, int numRows) {
        if(s.equals("")||numRows==1){
            return s;
        }
        char[] ca= new char[s.length()];
        char[] item = s.toCharArray();
        int speed = numRows*2-2;
        int speed2 = speed;
        int index=0;
        int line = s.length()%speed==0?s.length()/speed:s.length()/speed+1;
        for (int a=0;a<numRows;a++){
            speed2=speed-2*a;
            for (int b=0;b<line;b++){
                if (b*speed+a<s.length()){
                    ca[index]=item[b*speed+a];
                    index++;
                }
                if (speed2!=0&&(b*speed+a+speed2)%speed!=0&&b*speed+a+speed2<s.length()){
                    ca[index]=item[b*speed+a+speed2];
                    index++;
                }
            }
        }
        return new String(ca);
    }
}
