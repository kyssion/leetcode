package leetcode;

import java.util.ArrayList;
import java.util.List;

public class code2434_使用机器人打印字典序最小的字符串 {
    public static void main(String[] args) {
//        System.out.println(new code2434_使用机器人打印字典序最小的字符串().robotWithString(
//                "zzaa"
//        ));
        System.out.println(new code2434_使用机器人打印字典序最小的字符串().robotWithString(
                "bac"
        ));
//        System.out.println(new code2434_使用机器人打印字典序最小的字符串().robotWithString(
//                "bdda"
//        ));
//        System.out.println(new code2434_使用机器人打印字典序最小的字符串().robotWithString(
//                "vzhofnpo"
//        ));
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
        boolean[] used = new boolean[s.length()];
        int[] stack = new int[s.length()];
        int sIndex = 0;
        StringBuilder sb = new StringBuilder();
        for(int i = 0,index=0; i<26&&index<s.length()-1; i++){
            while(sIndex!=0&&chars[stack[sIndex-1]]<=i+'a'){
                sIndex--;
                used[stack[sIndex]] = true;
                sb.append(chars[stack[sIndex]]);
            }
            List<Integer> list = mapList.get(i);
            if(list.isEmpty()){
                continue;
            }
            // todo 这里的栈还是有问题
            for (int newIndex : list) {
                if (newIndex >= index) {
                    sb.append(chars[newIndex]);
                    used[newIndex] = true;
                    index++;
                    while(index<s.length() && index<newIndex){
                        stack[sIndex++] = index++;
                    }
                }
            }
        }
        for(int i=s.length()-1;i>=0;i--){
            if(!used[i]){
                sb.append(chars[i]);
            }
        }
        return sb.toString();
    }
}
