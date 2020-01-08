package leetcode.num201_250;

import leetcode.util.ShowUtil;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * 可以使用 arr进行优化这里就不讨论了
 */
public class code212_单词搜索 {

    public static void main(String[] args) {
        List<String> item = new code212_单词搜索().findWords(
                new char[][] {
                        {'o', 'a', 'a', 'n'},
                        {'e', 't', 'a', 'e'},
                        {'i', 'h', 'k', 'r'},
                        {'i', 'f', 'l', 'v'}
                },
                new String[] {"ervlka","oaanervlfiietakhf","aaathk","oath","e","ea","eat","eath", "eathf"}
//                new String[] {"ervlka","e"}
        );
        ShowUtil.showList(item, true);
    }

    class Item {
        boolean isWord = false;
        Map<Character, Item> next = new HashMap<>();
    }

    public List<String> findWords(char[][] board, String[] words) {
        Map<Character, Item> map = new HashMap<>();
        boolean[][] findIndex = new boolean[board.length][board[0].length];
        for (int a = 0; a < words.length; a++) {
            Map<Character, Item> rootMap = map;
            for (int i = 0; i < words[a].length(); i++) {
                char p = words[a].charAt(i);
                if (rootMap.containsKey(p)) {
                    Item next = rootMap.get(p);
                    if (i == words[a].length() - 1) {
                        next.isWord = true;
                    }
                    rootMap = next.next;
                } else {
                    Item item = new Item();
                    if (i == words[a].length() - 1) {
                        item.isWord = true;
                    }
                    rootMap.put(p, item);
                    rootMap = item.next;
                }
            }
        }
        Set<String> findedSet = new HashSet<>();
        List<String> find = new ArrayList<>();
        for (int a = 0; a < board.length; a++) {
            for (int b = 0; b < board[a].length; b++) {
                findList(findIndex, board, a, b, map, find, new StringBuilder(),findedSet);
            }
        }
        return find;
    }

    private void findList(boolean[][] findIndex, char[][] board, int top, int left, Map<Character, Item> map, List<String> find, StringBuilder speedWord,Set<String> findedSet) {
        if (top < 0 || left < 0 || top >= board.length || left >= board[top].length || findIndex[top][left] || !map.containsKey(board[top][left])) {
            return;
        }
        char now = board[top][left];
        findIndex[top][left] = true;
        speedWord.append(now);
        Item item = map.get(now);
        if (item.isWord) {
            String iii = speedWord.toString();
            if(!findedSet.contains(iii)){
                find.add(iii);
                findedSet.add(iii);
            }
        }
        findList(findIndex, board, top - 1, left, item.next, find, speedWord,findedSet);
        findList(findIndex, board, top + 1, left, item.next, find, speedWord,findedSet);
        findList(findIndex, board, top, left - 1, item.next, find, speedWord,findedSet);
        findList(findIndex, board, top, left + 1, item.next, find, speedWord,findedSet);
        speedWord.deleteCharAt(speedWord.length() - 1);
        findIndex[top][left] = false;
    }
}
