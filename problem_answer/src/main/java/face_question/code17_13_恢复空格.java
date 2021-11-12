package face_question;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public class code17_13_恢复空格 {

    public static void main(String[] args) {
        System.out.println(new code17_13_恢复空格().respace(
                new String[]{
                        "looked","just","like","her","brother"
                },"jesslookedjustliketimherbrother"
        ));
    }

    /**
     * 动态规划
     * @param dictionary
     * @param sentence
     * @return
     */
    public int respace(String[] dictionary, String sentence) {
        Set<String> set = new HashSet<>();
        Collections.addAll(set, dictionary);
        char[] ans = sentence.toCharArray();
        int[] speed = new int[ans.length];
        Arrays.fill(speed, Integer.MAX_VALUE);
        for (int a=0;a<ans.length;a++){
            for(int b=a;b>=0;b--){
                String item = String.valueOf(ans,b,a-b+1);
                if(set.contains(item)){
                    speed[a] = Math.min((b==0?0:speed[b-1]),speed[a]);
                }else{
                    speed[a] = Math.min((b==0?a-b+1:speed[b-1]+a-b+1),speed[a]);
                }
            }
        }
        return speed[ans.length-1];
    }


    /**
     * 字典树比hash快为啥呢
     * @param dictionary
     * @param sentence
     * @return
     */
    public int respace2(String[] dictionary, String sentence) {
        int n = sentence.length();

        Trie root = new Trie();
        for (String word: dictionary) {
            root.insert(word);
        }

        int[] dp = new int[n + 1];
        Arrays.fill(dp, Integer.MAX_VALUE);
        dp[0] = 0;
        for (int i = 1; i <= n; ++i) {
            dp[i] = dp[i - 1] + 1;

            Trie curPos = root;
            for (int j = i; j >= 1; --j) {
                int t = sentence.charAt(j - 1) - 'a';
                if (curPos.next[t] == null) {
                    break;
                } else if (curPos.next[t].isEnd) {
                    dp[i] = Math.min(dp[i], dp[j - 1]);
                }
                if (dp[i] == 0) {
                    break;
                }
                curPos = curPos.next[t];
            }
        }
        return dp[n];
    }
}

class Trie {
    public Trie[] next;
    public boolean isEnd;

    public Trie() {
        next = new Trie[26];
        isEnd = false;
    }

    public void insert(String s) {
        Trie curPos = this;

        for (int i = s.length() - 1; i >= 0; --i) {
            int t = s.charAt(i) - 'a';
            if (curPos.next[t] == null) {
                curPos.next[t] = new Trie();
            }
            curPos = curPos.next[t];
        }
        curPos.isEnd = true;
    }


}
