package kyssion.leetcode.num201_250;

import com.sun.org.apache.xpath.internal.operations.Bool;

import java.util.*;

public class code208_前缀树 {


    /**
     * ["Trie","insert","search","search","search","startsWith","startsWith","startsWith"]
     * [[],["hello"],["hell"],["helloa"],["hello"],["hell"],["helloa"],["hello"]]
     * [null,null,false,false,true,true,false,true]
     * @param args
     */

    public static void main(String[] args) {
        boolean ans;
        Trie trie = new Trie();
//        trie.insert("hello");
//        ans = trie.search("hell");   // 返回 false
//        ans = trie.search("helloa");     // 返回 false
//        ans = trie.search("hello");     // 返回 true
//
//        ans = trie.startsWith("hell"); // 返回 true
        ans = trie.startsWith("helloa"); // 返回 false
        ans = trie.startsWith("hello"); // 返回 true
    }

    static class Trie {

        List<Set<Character>> tree;
        Set<String> map;

        /**
         * Initialize your data structure here.
         */
        public Trie() {
            tree = new ArrayList<>();
            map = new HashSet<>();
        }

        /**
         * Inserts a word into the trie.
         */
        public void insert(String word) {
            insert(word.toCharArray(), 0);
            map.add(word);
        }

        private void insert(char[] arr, int index) {
            if (index >= arr.length) {
                return;
            }
            if (index >= tree.size()) {
                Set<Character> map = new HashSet<>();
                map.add(arr[index]);
                tree.add(map);
            } else {
                Set<Character> map = tree.get(index);
                map.add(arr[index]);
            }
            insert(arr, index + 1);
        }

        /**
         * Returns if the word is in the trie.
         */
        public boolean search(String word) {
            return map.contains(word);
        }

        /**
         * Returns if there is any word in the trie that starts with the given prefix.
         */
        public boolean startsWith(String prefix) {
            return startsWith(prefix.toCharArray(), 0);
        }

        private boolean startsWith(char[] arr, int index) {
            if (index >= arr.length) {
                return true;
            }
            if(index>=tree.size()){
                return false;
            }
            Set<Character> map = tree.get(index);
            if (!map.contains(arr[index])) {
                return false;
            }
            return startsWith(arr, index + 1);
        }
    }
}
