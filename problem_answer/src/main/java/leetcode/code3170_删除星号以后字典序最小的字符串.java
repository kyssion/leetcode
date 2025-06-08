package leetcode;

import java.util.*;

public class code3170_删除星号以后字典序最小的字符串 {

    public static void main(String[] args) {
        System.out.println(new code3170_删除星号以后字典序最小的字符串().clearStars("bc*ad*abc**"));
    }

    class CharItem{
        int index;
        char charInfo;
        CharItem(int index, char charInfo){
            this.index = index;
            this.charInfo = charInfo;
        }
    }
    public String clearStars(String s) {
        PriorityQueue<CharItem> queue = new PriorityQueue<>((x,y)->{
            if(x.charInfo != y.charInfo) return x.charInfo - y.charInfo;
            return y.index - x.index;
        });
        char[] chars = s.toCharArray();
        for(int i = 0; i<s.length(); i++){
            if(chars[i]=='*'){
                while(!queue.isEmpty()&&queue.peek().index>=i){
                    queue.poll();
                }
                if(!queue.isEmpty()){
                    chars[queue.poll().index] = '-';
                }
            }else{
                queue.add(new CharItem(i, chars[i]));
            }
        }
        StringBuilder sb = new StringBuilder();
        for(int i=0; i<s.length(); i++){
            if(chars[i]=='-' || chars[i]=='*'){
                continue;
            }
            sb.append(chars[i]);
        }
        return sb.toString();
    }
}
