package leetcode;

import java.util.ArrayList;
import java.util.List;

public class code2434_使用机器人打印字典序最小的字符串 {
    public static void main(String[] args) {
        System.out.println(new code2434_使用机器人打印字典序最小的字符串().robotWithString(
                "zzaa"
        ));
        System.out.println(new code2434_使用机器人打印字典序最小的字符串().robotWithString(
                "bac"
        ));
        System.out.println(new code2434_使用机器人打印字典序最小的字符串().robotWithString(
                "bdda"
        ));
        System.out.println(new code2434_使用机器人打印字典序最小的字符串().robotWithString(
                "vzhofnpo"
        ));
    }
    public String robotWithString(String s) {
        char[] chars = s.toCharArray();
        List<List<Integer>> mapList = new ArrayList<>();
        for(int i = 0; i < 26; i++){
            mapList.add(new ArrayList<>());
        }
        for(int i = 0; i < s.length(); i++){
            int cIndex = chars[i] - 'a';
            mapList.get(cIndex).add(i);
        }
        char[] stack = new char[s.length()];
        int sIndex = 0;
        StringBuilder sb = new StringBuilder();
        for(int i = 0,index=0; i<26&&index<s.length(); i++){
            while(sIndex>0&&stack[sIndex-1]<=i+'a'){
                sIndex--;
                sb.append(stack[sIndex]);
            }
            List<Integer> list = mapList.get(i);
            if(list.isEmpty()){
                continue;
            }
            for (int newIndex : list) {
                if (newIndex >= index) {
                    sb.append(chars[newIndex]);
                    while(index<s.length() && index<newIndex){
                        stack[sIndex++] = chars[index++];
                    }
                    index = newIndex+1;
                }
            }
        }
        while(sIndex>0){
            sb.append(stack[--sIndex]);
        }
        return sb.toString();
    }
}
