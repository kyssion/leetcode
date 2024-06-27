package leetcode.num2700_3000;

import org.ietf.jgss.GSSManager;

public class code2734_直性子串操作后的字典序列 {
    public static void main(String[] args) {
        System.out.println(new code2734_直性子串操作后的字典序列().smallestStringV2("acbbc"));
    }
    public String smallestString(String s) {
        char[] charInfo = s.toCharArray();
        boolean isStart = false;
        for (int i = 0; i < charInfo.length; i++) {
            if(charInfo[i] != 'a'){
                isStart = true;
            }
            if (!isStart){
                continue;
            }
            if (charInfo[i]=='a'){
                break;
            }
            charInfo[i] -=1;
        }
        if (!isStart){
            charInfo[charInfo.length-1]='z';
        }
        return new String(charInfo);
    }

    // todo
    public String smallestStringV2(String s) {
        char[]ch=s.toCharArray();
        boolean ji=false;
        for (int i = 0; i < s.length(); i++) {
            if(ch[i]=='a'){
                if(!ji){
                    continue;
                }
                else {
                    return new String(ch);
                }
            }
            ch[i]-=1;
            ji=true;
        }
        if(!ji){
            ch[s.length()-1]='z';
        }
        return new String(ch);
    }

    // todo 速度最快 -- 先排除边缘case -> 然后再执行
    public String smallestStringV3(String s) {
        StringBuilder res = new StringBuilder(s);
        int i=0;
        while(i < s.length() && s.charAt(i) == 'a'){
            i++;
        }
        if(s.length()==i){
            res.setCharAt(i-1, 'z');
            return res.toString();
        }
        boolean flg = false;
        for(; i<s.length(); i++){
            char x = s.charAt(i);
            if(x == 'a') break;
            res.setCharAt(i, (char)(x-1));
            flg = true;
        }
        if(i<s.length() && i==1 && !flg) res.setCharAt(i, 'z');
        return res.toString();
    }
}
