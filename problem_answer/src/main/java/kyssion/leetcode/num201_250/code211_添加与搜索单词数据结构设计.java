package kyssion.leetcode.num201_250;

public class code211_添加与搜索单词数据结构设计 {

    class Item {
        boolean isEnd;
        char info;
        Item[] nextOne;

        public Item() {
            nextOne = new Item[26];
        }
    }

    class WordDictionary {

        Item root;

        /**
         * Initialize your data structure here.
         */
        public WordDictionary() {
            root = new Item();
        }

        /**
         * Adds a word into the data structure.
         */
        public void addWord(String word) {
            addWord(word.toCharArray());
        }

        private void addWord(char[] wordArr) {
            if (wordArr.length == 0) {
                return;
            }
            Item item = this.root;
            char now = 0;
            for (int a = 0; a < wordArr.length; a++) {
                now = wordArr[a];
                if (item.nextOne[now - '0'] == null) {
                    item.nextOne[now - '0'] = new Item();
                    item.nextOne[now - '0'].info = now;
                }
                item = item.nextOne[now - '0'];
            }
            item.nextOne[now - '0'].isEnd = true;
        }

        /**
         * Returns if the word is in the data structure. A word could contain the dot character '.' to represent any one letter.
         */
        public boolean search(String word) {
            return search(word.toCharArray(), root.nextOne, 0);
        }

        public boolean search(char[] word, Item[] it, int index) {
            if(index==word.length){
                return false;
            }
            if (word[index] == '.') {
                for (int a = 0; a < it.length; a++) {
                    if (it[a] != null && search(word, it[a].nextOne, index + 1)) {
                        return true;
                    }
                }
                return false;
            } else {
                if (it[word[index - '0']] == null) {
                    return false;
                } else {
                    return search(word, it[word[index - '0']].nextOne, index + 1);
                }
            }
        }
    }
}
