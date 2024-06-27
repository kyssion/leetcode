package leetcode;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class code1542_找出最长的超赞子字符串 {
    public static void main(String[] args) {
        System.out.println(new code1542_找出最长的超赞子字符串().longestAwesome("3242415"));
    }
    public int longestAwesome(String s) {
        int[] item = new int[10];
        for (int i = 0; i < s.length(); i++) {
            item[s.charAt(i) - '0']++;
        }
        int baseLenght = 0;
        Arrays.sort(item);
        for (int j : item) {
            if (baseLenght == 0) {
                baseLenght = j;
                continue;
            }
            baseLenght += ((j >> 1) << 1);
        }
        return baseLenght;
    }

}
