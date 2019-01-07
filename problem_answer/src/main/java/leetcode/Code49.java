package leetcode;

import java.util.*;

public class Code49 {
    public static void main(String[] args) {
        System.out.println(new Code49().groupAnagrams(new String[]{"eat", "tea", "tan", "ate", "nat", "bat"}));
    }
    HashMap<String,Integer> itemList= new HashMap<>();
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> lists = new ArrayList<>();
        for (int a=0;a<strs.length;a++){
            char[] item =strs[a].toCharArray();
            Arrays.sort(item);
            String s = new String(item);
            if(!itemList.containsKey(s)){
                int index = lists.size();
                itemList.put(s,lists.size());
                lists.add(new ArrayList<>());
                lists.get(index).add(strs[a]);
            }else{
                lists.get(itemList.get(s)).add(strs[a]);
            }
        }
        return lists;
    }

    public List<List<String>> groupAnagrams2(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();

        for (String str : strs) {
            char[] chars = str.toCharArray();
            Arrays.sort(chars);
            String key = new String(chars);
            if (!map.containsKey(key)) {
                map.put(key, new ArrayList<>());
            }
            map.get(key).add(str);
        }

        return new ArrayList<>(map.values());
    }
}
