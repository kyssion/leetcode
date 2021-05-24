package leetcode.num651_700;

public class code664_奇怪的打印机 {
    public static void main(String[] args) {
        System.out.println(new code664_奇怪的打印机().strangePrinter("ababc"));
        System.out.println(new code664_奇怪的打印机().strangePrinter("aaabbb"));

    }
    public int strangePrinter(String s) {
        int[][] dp = new int[s.length()][s.length()];
        char[] item = s.toCharArray();
        for (int a=0;a<s.length();a++){
            for (int b=0;b<s.length()-a;b++){
                if (a==0){
                    dp[b][b] = 1;
                }else{
                   if(item[b]==item[b+a]){
                       dp[b][b+a] = 1+dp[b+1][b+a-1];
                   }else{
                       //todo 重新更新一下为两个数字的艰巨
                       dp[b][b+a] = 1+Math.min(dp[b][b+a-1],dp[b+1][b+a]);
                   }
                }
            }
        }
        return dp[0][s.length()-1];
    }
}
