package leetcode.num451_500;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;

public class code460_LRU缓存 {

    public static void main(String[] args) {

    }

    class LFUCache {
        Map<Integer,Integer> itemMap = new HashMap<>();
        Map<Integer,Integer> itemSpeed = new HashMap<>();
        Map<Integer, LinkedList<Integer>> speedList = new HashMap<>();
        int nowLength = 0;
        int maxLength = 0;

        public LFUCache(int capacity) {
            nowLength = 0;
            maxLength = capacity;
        }

        public int get(int key) {
            return 1;
        }

        public void put(int key, int value) {

        }
    }
}
