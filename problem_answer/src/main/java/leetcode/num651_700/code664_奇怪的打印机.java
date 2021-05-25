package leetcode.num651_700;

//todo 没有过
public class code664_奇怪的打印机 {
    public static void main(String[] args) {
        System.out.println(new code664_奇怪的打印机().strangePrinter("aa"));
        System.out.println(new code664_奇怪的打印机().strangePrinter("ababc"));
        System.out.println(new code664_奇怪的打印机().strangePrinter("aba"));
        System.out.println(new code664_奇怪的打印机().strangePrinter("aaabb"));
    }
    public int strangePrinter(String s) {
        int[][] dp = new int[s.length()][s.length()];
        char[] item = s.toCharArray();
        for (int a=0;a<s.length();a++){
            for (int b=0;b<s.length()-a;b++){
                if (a==0){
                    dp[b][b] = 1;
                }else{
                    int start = b;
                    int end = b+a;
                    while(start<end&&item[start]==item[start+1]){
                        start++;
                    }
                    while(start<end&&item[end]==item[end-1]){
                        end--;
                    }
                    if (start==end){
                        dp[b][b+a] = 1;
                        continue;
                    }
                   if(item[start]==item[end]){
                       dp[b][b+a] = 1+dp[start+1][end -1];
                   }else{
                       dp[b][b+a] = 1+Math.min(dp[start+1][b+a],dp[b][end-1]);
                   }
                }
            }
        }
        return dp[0][s.length()-1];
    }
}
