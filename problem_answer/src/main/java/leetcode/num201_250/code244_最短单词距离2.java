package leetcode.num201_250;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class code244_最短单词距离2 {
    /**
     *
     */
    class WordDistance {
        Map<String, List<Integer>> codeMap = new HashMap<>();

        public WordDistance(String[] words) {
            int index = 0;
            for (String item : words) {
                List<Integer> needList = codeMap.computeIfAbsent(item, k -> new ArrayList<>());
                needList.add(index++);
            }
        }

        public int shortest(String word1, String word2) {
            List<Integer> list1 = codeMap.get(word1);
            List<Integer> list2 = codeMap.get(word2);
            int index1 = 0;
            int index2 = 0;
            int min= Integer.MAX_VALUE;
            while (index1 < list1.size() && index2 < list2.size()) {
                int one = list1.get(index1);
                int two = list2.get(index2);
                if(one<two){
                    min = Math.min(min,two-one);
                    index1++;
                }else{
                    min = Math.min(min,one-two);
                    index2++;
                }
            }
            return min;
        }
    }
}
