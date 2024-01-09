package leetcode_new;

public class code_2707 {
    public static void main(String[] args) {
        System.out.println(new code_2707().minExtraChar("leetscode",new String[]{
                "leet","code","leetcode"
        }));
    }

    public int minExtraChar(String s, String[] dictionary) {
        char[] baseChars = s.toCharArray();
        int[] dp = new int[baseChars.length];
        int[] beforeNum = new int[dictionary.length];
        for (int a=0;a<dp.length;a++){
            int baseNum =a==0?9999999: dp[a-1];
            for (int b=0;b<dictionary.length;b++) {
                if (dictionary[b].length() - 1 > a) {
                    beforeNum[b] = -1;
                    continue;
                }
                char[] nowChar = dictionary[b].toCharArray();
                int index = a;
                boolean isOk = true;
                for (int c = nowChar.length - 1; c >= 0 && index >= 0; c--, index--) {
                    if (nowChar[c] != baseChars[index]) {
                        isOk = false;
                        break;
                    }
                }
                if (isOk){
                    beforeNum[b] = nowChar.length;
                }else{
                    beforeNum[b] = -1;
                }
            }
            for (int b=0;b<dictionary.length;b++){
                if(beforeNum[b]==-1){
                    dp[a] = Math.min(dp[a],baseNum+1);
                }else{
                    dp[a] = Math.min(dp[a], beforeNum[b]-1==a? 0 : dp[a-beforeNum[b]-1]);
                }
            }
        }
        return dp[baseChars.length-1];
    }
}
