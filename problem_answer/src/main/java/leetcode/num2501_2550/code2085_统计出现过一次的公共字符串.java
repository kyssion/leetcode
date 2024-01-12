package leetcode.num2501_2550;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

public class code2085_统计出现过一次的公共字符串 {
    public static void main(String[] args) {
        System.out.println( new code2085_统计出现过一次的公共字符串().countWords(
                new String[]{"a","ab"},new String[]{"a","a","a","ab"}
        ));
    }


    public int countWordsV4(String[] words1, String[] words2) {
        Map<String ,Integer> word1Map = new HashMap<>();
        for(String item1 : words1){
            if(word1Map.containsKey(item1)){
                word1Map.put(item1,0);
            }else{
                word1Map.put(item1,1);
            }
        }
        int ans = 0;
        for(String item2 : words2){
            if(word1Map.containsKey(item2)){
                int value = word1Map.get(item2);
                if (value==1){
                    ans++;
                    word1Map.put(item2,-1);
                }else if ( value == -1){
                    ans--;
                    word1Map.put(item2, 0);
                }
            }
        }
        return ans;
    }

    // 双map
    public int countWords(String[] words1, String[] words2) {
        Map<String ,Integer> word1Map = new HashMap<>();
        Map<String ,Integer> word2Map = new HashMap<>();
        for (String item1 : words1) {
            int oldValue = word1Map.getOrDefault(item1,0);
            if (oldValue==1){
                continue;
            }
            word1Map.put(item1,oldValue+1);
        }
        int allNum = 0;
        for (String item1 : words2) {
            int oldV1Value = word1Map.getOrDefault(item1,0);
            if(oldV1Value==0){
                continue;
            }
            int oldValue = word2Map.getOrDefault(item1,0);
            if (oldValue==1){
                allNum--;
            }
            if(oldValue==0){
                allNum++;
            }
            word1Map.put(item1,oldValue+1);
        }
        return allNum;
    }

    //  todo 优化的思路 , 不用记录数量, 记录状态就行. 因为这个存在两种状态 , 1和大于1 所以激励数量会增加复杂度
    public int countWordsV3(String[] words1, String[] words2) {
        Map<String,Integer> map = new HashMap<>();
        int ans = 0;
        for(String key : words1) {
            if(map.containsKey(key)) {
                map.put(key,0);
            } else {
                map.put(key,1);
            }
        }
        for(String key : words2) {
            if(map.containsKey(key)) {
                int val = map.get(key);
                if(val == 1) {
                    ans++;
                    map.put(key,-1);
                } else if(val == -1) {
                    ans--;
                    map.put(key,0);
                }
            }
        }
        return ans;
    }

        // 速度不是最快的
    public int countWordsV1(String[] words1, String[] words2) {
        Map<String , Integer[]> mapInfo = new HashMap<>();
        for (String s : words1) {
            Integer[] oldValue = mapInfo.getOrDefault(s, new Integer[]{0, 0});
            oldValue[0]++;
            mapInfo.put(s, oldValue);
        }
        int allNum = 0;
        for (String s : words2) {
            Integer[] world1Value = mapInfo.get(s);
            if (world1Value==null || world1Value[0]!=1){
                continue;
            }
            world1Value[1]++;
            if (world1Value[1]==1){
                allNum++;
            }
            if (world1Value[1]==2){
                allNum--;
            }
        }
        return allNum;
    }
}
