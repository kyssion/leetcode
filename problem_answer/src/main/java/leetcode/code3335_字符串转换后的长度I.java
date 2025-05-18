package leetcode;

import java.util.ArrayList;
import java.util.List;

public class code3335_字符串转换后的长度I {
    public static void main(String[] args) {
        System.out.println(new code3335_字符串转换后的长度I().lengthAfterTransformations("abcdefghijklmnopqrstuvwxyz",25));
    }

    public void sortColors(int[] nums) {
        int h = 0;
        int b = 0;
        for (int num : nums) {
            switch (num) {
                case 0:
                    h++;
                    break;
                case 1:
                    b++;
                    break;
            }
        }
        for (int a=0;a<nums.length;a++){
            if(h!=0){
                nums[a] = 0;
                h--;
            }else if (b!=0){
                nums[a] = 1;
                b--;
            }else{
                nums[a] = 2;
            }
        }
    }

    public List<String> getLongestSubsequence(String[] words, int[] groups) {
        List<String> char0 = new ArrayList<>();
        for(int a=1;a<words.length;a++){
            if(groups[a]!=groups[a-1]){
                char0.add(words[a-1]);
            }
        }
        char0.add(words[words.length-1]);
        return char0;
    }
    public List<String> getLongestSubsequence1(String[] words, int[] groups) {
        List<String> char0 = new ArrayList<>();
        boolean char0Index = true;
        List<String> char1 = new ArrayList<>();
        boolean char1Index = true;
        for(int a=0;a<words.length;a++){
            // 添加char0
            if(groups[a]==0){
                if(char0Index){
                    char0Index = false;
                    char0.add(words[a]);
                }
                if(!char1Index){
                    char1Index = true;
                    char1.add(words[a]);
                }
            }
            if(groups[a]==1){
                if(!char0Index){
                    char0Index = true;
                    char0.add(words[a]);
                }
                if(char1Index){
                    char1Index = false;
                    char1.add(words[a]);
                }
            }
        }
        if(char0.size()<char1.size()){
            return char1;
        }
        return char0;
    }

    // 动态规划 --
//    public int lengthAfterTransformationsDP(String s, int t) {
//        int n = s.length();
//        int[] x = new int[n];
//        int maxVal = 0;
//        for(int i = 0;i<n;i++){
//            x[i] = s.charAt(i) - 'a' + t;
//            maxVal = Math.max(maxVal, x[i]);
//        }
//        int[] dp = new int[maxVal + 1];
//        for(int i = 0;i<=maxVal;i++){
//            if(i<26){
//                dp[i] = 1;
//            }
//            else{
//                dp[i] = (dp[i-26] + dp[i-25]) % 1000000007;
//            }
//        }
//        int res = 0;
//        for(int i: x){
//            res += dpi];
//            res %= 1000000007;
//        }
//        return res;
//    }
    // 预处理dp todo -- 这个题目有一个有意思的地方就是 其实每一个字符对长度的影响其实 如果只看自己其实没有变化的 .
    // 比如  a 操作 27 次 才会多了一个 ab ...
    // 这个问题看似关联其实没有管理 , 同样的思维模式 , 比如蚂蚁相向而行见面之后就反转 ... 其实本质上和碰面不反转一样的.
    class Solution {
        private static final int MOD = (int) (1e9 + 7);
        private static final int MAX_T = (int) 1e5;  // 题目给定的 t 的最大范围
        private static final int MX = 26;            // 字母表大小（a-z）
        private static final long[][] dp = new long[MX][MAX_T + 1];

        // 静态初始化块，在类加载时执行预处理
        static {
            // 初始化：t=0 时，每个字符的长度都是 1
            for (int ch = 0; ch < MX; ch++) {
                dp[ch][0] = 1;  // 还未转换时，只有自己
            }

            // 动态规划预处理
            for (int t = 1; t <= MAX_T; t++) {
                for (int ch = 0; ch < MX; ch++) {
                    if (ch == 25) {
                        // 如果当前字符是 'z'，则替换为 'a' 和 'b'，长度变为两者之和
                        dp[ch][t] = (dp[0][t - 1] + dp[1][t - 1]) % MOD;
                    } else {
                        // 其他字符替换为下一个字符
                        dp[ch][t] = dp[ch + 1][t - 1];
                    }
                }
            }
        }

        public int lengthAfterTransformations(String s, int t) {
            long res = 0;
            for (char c : s.toCharArray()) {
                int ch = c - 'a';  // 将字符转换为 0-25 的索引
                res = (res + dp[ch][t]) % MOD;
            }
            return (int) res;
        }
    }

    public int lengthAfterTransformations(String s, int t, List<Integer> nums) {
        int ans=0;
        int mod=(int) (1e9+7);
        int map[][]=new int[2][26];
        for(char c:s.toCharArray()) {
            map[0][c-'a']++;
        }
        int before=0;
        int next = 1;
        for(int i=1;i<=t;i++) {
            for(int j=0;j<=25;j++) {
                int num = nums.get(j);
                int nowNum = map[before][j];
                while(num>0) {
                    int nextIndex = (j+num)%26;
                    map[before][nextIndex]=(map[before][nextIndex]+nowNum)%mod;
                    num--;
                }
            }
            int p = before;
            before = next;
            next = p;
        }
        if(t%2==1){
            before = next;
        }
        for(int i:map[before]) {
            ans=(ans+i)%mod;
        }
        return ans;
    }

    // 二维dp todo
    public int lengthAfterTransformationsDP(String s, int t) {
        int ans=0;
        int mod=(int) (1e9+7);
        int map[][]=new int[t+1][26];
        for(char c:s.toCharArray()) {
            map[0][c-'a']++;
        }
        for(int i=1;i<=t;i++) {
            for(int j=1;j<26;j++) {
                map[i][j]=map[i-1][j-1];
            }
            map[i][0]=(map[i][0]+map[i-1][25])%mod;
            map[i][1]=(map[i][1]+map[i-1][25])%mod;
        }
        for(int i:map[t]) {
            ans=(ans+i)%mod;
        }
        return ans;
    }
    int mod = 1000000007;
    public int lengthAfterTransformations(String s, int t) {
        int[] charMap = new int[26];
        for (int i = 0; i < s.length(); i++){
            charMap[s.charAt(i) - 'a']++;
        }
        int length = s.length();
        int ans = 0;
        int index = 0;
        while(t>0){
            int zIndex = getIndex(index-1);
            int nowNum = charMap[zIndex];
            index--;
            int aIndex = getIndex(index);
            int bIndex = getIndex(index+1);
            charMap[aIndex] = nowNum;
            charMap[bIndex] = (charMap[bIndex] + nowNum)%mod;
            ans = (ans + nowNum)%mod;
            t--;
        }
        return ans%mod+length;
    }
    public int getIndex(int index){
        if(index>=0){
            return index;
        }
        int now = index%26;
        if(now==0){
            return now;
        }
        return 26+now;
    }
}
