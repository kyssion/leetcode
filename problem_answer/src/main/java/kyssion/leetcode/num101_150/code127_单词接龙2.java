package kyssion.leetcode.num101_150;

import kyssion.leetcode.util.BuildUtil;

import java.util.List;

public class code127_单词接龙2 {
    public static void main(String[] args) {
        System.out.println(new code127_单词接龙2().ladderLength(
                "hit", "cog", BuildUtil.createList(
                        new String[]{"hot", "dot", "dog", "lot", "log", "cog"}
                )
        ));
    }

    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        isUse = new boolean[wordList.size()];
        return ans(beginWord, endWord, wordList);
    }

    boolean[] isUse;

    public int ans(String beginWord, String endWord, List<String> wordList) {
        int min = -1;
        if (beginWord.equals(endWord)) {
            return 0;
        }
        for (int a = 0; a < wordList.size(); a++) {
            if (!isUse[a] && isChangeOne(beginWord, wordList.get(a))) {
                isUse[a] = true;
                int next = ans(wordList.get(a), endWord, wordList);
                if (next != -1) {
                    if (min == -1) {
                        min = next;
                    } else {
                        min = Math.min(min, next);
                    }
                }
                isUse[a] = false;
            }
        }
        return min;
    }

    public boolean isChangeOne(String one, String two) {
        if (one.length() != two.length()) {
            return false;
        }
        int diff = 0;
        for (int a = 0; a < two.length(); a++) {
            if (one.charAt(a) != two.charAt(a)) {
                diff++;
            }
            if (diff > 1) {
                return false;
            }
        }
        return true;
    }

}
