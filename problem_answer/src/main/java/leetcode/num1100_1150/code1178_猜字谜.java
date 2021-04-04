package leetcode.num1100_1150;

import java.util.ArrayList;
import java.util.List;

public class code1178_猜字谜 {

    //思路不对
    public static void main(String[] args) {
        System.out.println(new code1178_猜字谜().findNumOfValidWords(
                new String[]{
                        "aaaa","asas","able","ability","actt","actor","access"
                },new String[]{
                        "aboveyz","abrodyz","abslute","absoryz","actresz","gaswxyz"
                }
        ));
    }

    public List<Integer> findNumOfValidWords(String[] words, String[] puzzles) {
        int[] map = new int[26];
        for (String word : words) {
            boolean[] find = new boolean[26];
            for (char i : word.toCharArray()) {
                if (!find[i - 'a']) {
                    map[i - 'a']++;
                    find[i - 'a'] = true;
                }
            }
        }
        int max = 0;
        for (int j : map) {
            max = Math.max(max, j);
        }
        List<Integer> list = new ArrayList<>(puzzles.length);
        for (String puzzle : puzzles) {
            boolean[] find = new boolean[26];
            for (char i : puzzle.toCharArray()) {
                if (!find[i - 'a']) {
                    find[i - 'a'] = true;
                }
            }
            int now = max;
            for (int b = 0; b < find.length; b++) {
                if (!find[b]) {
                    now = now - map[b];
                }
            }
            list.add(now);
        }
        return list;
    }
}
