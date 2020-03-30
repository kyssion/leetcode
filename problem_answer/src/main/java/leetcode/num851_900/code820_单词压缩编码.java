package leetcode.num851_900;

import java.util.Arrays;

/**
 * 使用的字典树 , 使用排序方法 , 使用动态规划的方法都可以实现的相关的功能
 */
public class code820_单词压缩编码 {

    public static void main(String[] args) {
        System.out.println( new code820_单词压缩编码.Solution().minimumLengthEncoding(
                new String[]{
                        "timell", "abctimell"
                }
        ));
    }

    /**
     * 字典树
     */
    static class Solution {
        public int minimumLengthEncoding(String[] words) {
            int maxLength = 0;
            TreeNode rootNode = new TreeNode();
            for (String item : words){
                TreeNode parent = rootNode;
                boolean isP = true; //是否是完全匹配的
                int deleteNum = 0;//补正
                for(int start = item.length()-1; start>=0;start--){
                    TreeNode[] itemNode = parent.childer;
                    TreeNode nowNode = itemNode[item.charAt(start)-'a'];
                    // 没有匹配上三种情况 , 1.  当前字典树长度长于当前的list 2. 当前的短于当前的字典树
                    // 这里使用不排序的方法 ,  使用排序的话可以直接保证后端的绝对短于之前的
                    if(nowNode == null){
                        //查看当前有没有其他的串可以拼接
                        if (isP&&parent.count == 0) { // TODO 这个初始化的过程以后需要研究一下 ,  边界的问题
                            deleteNum = item.length() - start -1+(parent==rootNode?0:1);
                        }
                        nowNode = new TreeNode();
                        parent.count++;
                        itemNode[item.charAt(start)-'a'] = nowNode;
                        isP = false;
                    }
                    parent = nowNode;
                }
                if(!isP){
                    maxLength+= item.length()+1-deleteNum;
                }
            }
            return maxLength;
        }
        class TreeNode {
            TreeNode[] childer = new TreeNode[26];
            int count = 0;
        }
    }

    class Solution2 {
        public int minimumLengthEncoding(String[] words) {
            int len = 0;
            Trie trie = new Trie();
            // 先对单词列表根据单词长度由长到短排序
            Arrays.sort(words, (s1, s2) -> s2.length() - s1.length());
            // 单词插入trie，返回该单词增加的编码长度
            for (String word: words) {
                len += trie.insert(word);
            }
            return len;
        }
        // 定义tire
        class Trie {
            TrieNode root;
            public Trie() {
                root = new TrieNode();
            }
            public int insert(String word) {
                TrieNode cur = root;
                boolean isNew = false;
                // 倒着插入单词
                for (int i = word.length() - 1; i >= 0; i--) {
                    int c = word.charAt(i) - 'a';
                    if (cur.children[c] == null) {
                        isNew = true; // 是新单词
                        cur.children[c] = new TrieNode();
                    }
                    cur = cur.children[c];
                }
                // 如果是新单词的话编码长度增加新单词的长度+1，否则不变。
                return isNew? word.length() + 1: 0;
            }
        }

        class TrieNode {
            char val;
            TrieNode[] children = new TrieNode[26];

            public TrieNode() {}
        }
    }


}
