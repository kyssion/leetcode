package leetcode.num401_450;

import java.util.*;

public class code433_最小基因变化 {

    public static void main(String[] args) {
        System.out.println(new code433_最小基因变化().minMutation("AAAAAAAA", "CCCCCCCC", new String[]{
                "AAAAAAAA", "AAAAAAAC", "AAAAAACC", "AAAAACCC", "AAAACCCC", "AACACCCC", "ACCACCCC", "ACCCCCCC", "CCCCCCCA"
        }));
    }


    public int minMutation(String beginWord, String endWord, String[] bank) {
        if (bank == null || bank.length == 0)
            return -1;
        if (beginWord.equals(endWord)) {
            return 0;
        }
        //hashset的好处：去重也完成了
        //开始端
        HashSet<String> start = new HashSet<>();
        //结束端
        HashSet<String> end = new HashSet<>();
        //所有字符串的字典
        HashSet<String> dic = new HashSet<>(Arrays.asList(bank));
        start.add(beginWord);
        end.add(endWord);
        if (!dic.contains(endWord))
            return -1;
        int ans = bfs(start, end, dic, 0);
        return ans == 0 ? -1 : ans;
    }

    public int bfs(HashSet<String> begin, HashSet<String> end, HashSet<String> dic, int l) {
        if (begin.size() == 0)
            return 0;
        if (begin.size() > end.size()) {//双端查找，为了优化时间，永远用少的去找多的，比如开始的时候塞进了1000个，而结尾只有3个，则肯定是从少的那一端开始走比较好
            return bfs(end, begin, dic, l);
        }
        dic.removeAll(begin);
        HashSet<String> next = new HashSet<>();
        for (String s : begin) {
            if (end.contains(s)) {
                return l;
            } else {
                for (String p : dic) {
                    if (s.length() == p.length()) {
                        int diff = 0;
                        for (int a = 0; a < s.length(); a++) {
                            if (s.charAt(a) != p.charAt(a)) {
                                if (diff == 0) {
                                    diff++;
                                } else {
                                    diff++;
                                    break;
                                }
                            }
                        }
                        if (diff == 1) {
                            next.add(p);
                        }
                    }
                }
            }
        }
        return bfs(next, end, dic, l + 1);
    }

    /**
     * 格式化代码
     * @param start
     * @param end
     * @param bank
     * @return
     */
    public int minMutation2(String start, String end, String[] bank) {
        int[] ans = {Integer.MAX_VALUE};
        helper(start, end, bank, new boolean[bank.length], ans, 0);
        return ans[0] == Integer.MAX_VALUE ? -1 : ans[0];
    }

    private void helper(String now, String end, String[] bank, boolean[] flag, int[] ans, int res) {
        if (now.equals(end)) {
            ans[0] = Math.min(ans[0], res);
        } else {
            for (int i = 0; i < bank.length; i++) {
                if (!flag[i] && mutation(now, bank[i])) {
                    flag[i] = true;
                    helper(bank[i], end, bank, flag, ans, res + 1);
                    flag[i] = false;
                }
            }
        }
    }


    private boolean mutation(String a, String b) {
        int ans = 0;
        for (int i = 0; i < 8; i++)
            if (a.charAt(i) != b.charAt(i))
                ans++;
        return ans == 1;
    }
}
