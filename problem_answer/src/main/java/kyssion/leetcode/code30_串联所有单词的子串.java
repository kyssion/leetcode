package kyssion.leetcode;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class code30_串联所有单词的子串 {
    public List<Integer> findSubstring(String s, String[] words) {
        int LEN = words.length * words[0].length();
        Map<String, Integer> map = new HashMap<>();
        for (String word : words) {
            if (map.containsKey(word)) {
                map.put(word, map.get(word) + 1);
            } else {
                map.put(word, 1);
            }
        }
        int wordLength = words[0].length();
        List<Integer> list = new ArrayList<>();
        for (int a = 0; a < s.length() - LEN; a++) {
            String item = s.substring(a, wordLength);
            if (map.containsKey(item)){
                map.put(item,map.get(item)-1);
                if (canIn(s, a + wordLength, map, LEN, wordLength)) {
                    list.add(a);
                }
                map.put(item,map.get(item)+1);
            }
        }
        return list;
    }

    public boolean canIn(String s, int start, Map<String, Integer> map, int LEN, int wordLength) {
        if(start+wordLength>=LEN){
            return false;
        }
        boolean isTrue= false;
        String item = s.substring(start,wordLength);
        if(map.containsKey(map)){
            map.put(item,map.get(item)-1);
            if(canIn(s,start+wordLength,map,LEN,wordLength)){
                isTrue=true;
            }
            map.put(item,map.get(item)+1);
            return isTrue;
        }
        return isTrue;
    }
}
