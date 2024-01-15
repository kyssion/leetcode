package leetcode.num2001_2500;

import introductionToAlgorithms.chapter_02.Alorithms001_插入排序_冒泡排序;

public class code2182_构造限制重复的字符串 {
    public static void main(String[] args) {
        System.out.println(new code2182_构造限制重复的字符串().repeatLimitedString(
                "aababab" , 2
        ));
    }
    public String repeatLimitedString(String s, int repeatLimit) {
        int[] charNum = new int[26];
        for (int a=0;a<s.length();a++){
            charNum[s.charAt(a)-'a']++;
        }
        StringBuilder ans = new StringBuilder();
        int now = charNum.length-1;
        int before = charNum.length-1;
        while (before>=0){
            while(now >=0 && charNum[now]==0){
                now--;
            }
            before = now-1;
            while(before>=0 && charNum[before]==0){
                before--;
            }
            if (charNum[now]<=repeatLimit){
                ans.append(String.valueOf((char) ('a' + now)).repeat(Math.max(0, charNum[now])));
                now = before;
            }else{
                ans.append(String.valueOf((char) ('a' + now)).repeat(repeatLimit));
                if(before==-1){
                    break;
                }
                ans.append((char)('a'+before));
                charNum[now] -= repeatLimit;
                charNum[before]--;
            }
        }
        return ans.toString();
    }


    // todo 写法1 , 循环更新
    public String repeatLimitedStringV1(String s, int repeatLimit) {
        int[] charNum = new int[26];
        for (int a=0;a<s.length();a++){
            charNum[s.charAt(a)-'a']++;
        }
        StringBuilder ans = new StringBuilder();
        int now = charNum.length-1;
        int before = charNum.length-1;
        while (before>=0){
            while(now >=0 && charNum[now]==0){
                now--;
            }
            before = now-1;
            while(before>=0 && charNum[before]==0){
                before--;
            }
            int speed = 0;
            while(charNum[now]>0){
                if (speed==repeatLimit){ // todo 这里需要想一下 , 算法里其实这里就是前一个取完之后要干啥 , 所以需要处理下边界值
                    if (before==-1){
                        break;
                    }
                    ans.append((char)( 'a'+before));
                    charNum[before]--;
                    speed=0;
                    while(before>=0 && charNum[before]==0){
                        before--;
                    }
                }else{
                    ans.append((char) ('a'+now));
                    charNum[now]--;
                    speed++;
                }
            }
        }
        return ans.toString();
    }
}
