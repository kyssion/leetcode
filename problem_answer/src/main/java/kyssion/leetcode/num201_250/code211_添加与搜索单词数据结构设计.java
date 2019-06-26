package kyssion.leetcode.num201_250;

public class code211_添加与搜索单词数据结构设计 {

    public static void main(String[] args) {
        new code211_添加与搜索单词数据结构设计().test();
    }

    public void test(){
        WordDictionary2 dictionary = new WordDictionary2();
        dictionary.addWord("bad");
        dictionary.addWord("bada");
        dictionary.addWord("mad");
        dictionary.addWord("madd");
        dictionary.addWord("ddxx");
        System.out.println( dictionary.search("bad"));

    }

    class Item {
        boolean isEnd;
        char info;
        Item[] nextOne;

        public Item() {
            nextOne = new Item[26];
        }
    }

    class WordDictionary2 {
        class TrieNode {
            public TrieNode[] children = new TrieNode[26];
            public String item = "";
        }

        private TrieNode root = new TrieNode();

        /**
         * Initialize your data structure here.
         */
        public WordDictionary2() {
        }

        /**
         * Adds a word into the data structure.
         */
        public void addWord(String word) {
            TrieNode node = root;
            for (char c : word.toCharArray()) {
                if (node.children[c - 'a'] == null) {
                    node.children[c - 'a'] = new TrieNode();
                }
                node = node.children[c - 'a'];
            }
            node.item = word;
        }

        /**
         * Returns if the word is in the data structure. A word could contain the dot character '.' to represent any one letter.
         */
        public boolean search(String word) {
            return match(word.toCharArray(), 0, root);
        }

        private boolean match(char[] chs, int k, TrieNode node) {
            if (k == chs.length) return !node.item.equals("");
            if (chs[k] != '.') {
                return node.children[chs[k] - 'a'] != null && match(chs, k + 1, node.children[chs[k] - 'a']);
            } else {
                for (int i = 0; i < 26; i++) {
                    if (node.children[i] != null) {
                        if (match(chs, k + 1, node.children[i])) {
                            return true;
                        }
                    }
                }
            }
            return false;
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
                if (item.nextOne[now - 'a'] == null) {
                    item.nextOne[now - 'a'] = new Item();
                    item.nextOne[now - 'a'].info = now;
                }
                item = item.nextOne[now - 'a'];
            }
            item.isEnd = true;
        }

        /**
         * Returns if the word is in the data structure. A word could contain the dot character '.' to represent any one letter.
         */
        public boolean search(String word) {
            return search(word.toCharArray(), root.nextOne, 0);
        }

        public boolean search(char[] word, Item[] it, int index) {
            if (index == word.length) {
                return false;
            }
            char item = word[index];
            if (index == word.length - 1) {
                if (item == '.') {
                    for (Item value : it) {
                        if (value != null && value.isEnd) {
                            return true;
                        }
                    }
                    return false;
                } else {
                    for (Item value : it) {
                        if (value != null && value.info == word[index] && value.isEnd) {
                            return true;
                        }
                    }
                    return false;
                }
            }else{
                if (word[index] == '.') {
                    for (Item value : it) {
                        if (value != null && search(word, value.nextOne, index + 1)) {
                            return true;
                        }
                    }
                    return false;
                } else {
                    if (it[word[index] - 'a'] == null) {
                        return false;
                    } else {
                        return search(word, it[word[index] - 'a'].nextOne, index + 1);
                    }
                }
            }
        }
    }
}
