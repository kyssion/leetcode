package leetcode;

public class code2109_向字符串添加空格 {
    public String addSpaces(String s, int[] spaces) {
        char[] item = s.toCharArray();
        StringBuilder sb = new StringBuilder();
        for (int i = 0,index = 0; i < s.length(); i++) {
            if(index<spaces.length && i==spaces[index]) {
                sb.append(' ');
                index++;
            }
            sb.append(item[i]);
        }
        return sb.toString();
    }
}
