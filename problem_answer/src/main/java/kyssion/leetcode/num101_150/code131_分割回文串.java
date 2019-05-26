package kyssion.leetcode.num101_150;

import java.util.*;

public class code131_分割回文串 {
    public List<List<String>> partition(String s) {
        Map<Integer, List<List<String>>> cashe = new HashMap<>();
        char[] item = s.toCharArray();
        List<List<String>> lists;
        for (int a = 0; a < item.length; a++) {
            if (a == 0) {
                lists = new ArrayList<>();
                lists.add(Collections.singletonList(new String(item, 0, 1)));
                cashe.put(0, lists);
            } else {

            }
        }
        return cashe.get(s.length() - 1);
    }
}
