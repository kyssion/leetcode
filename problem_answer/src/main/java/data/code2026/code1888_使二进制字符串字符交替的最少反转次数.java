package data.code2026;

public class code1888_使二进制字符串字符交替的最少反转次数 {
    public static void main(String[] args) {
        System.out.println( new code1888_使二进制字符串字符交替的最少反转次数().minFlips("111000"));
    }
    public int minFlips(String s) {
        char[] cItem = s.toCharArray();
        int[][] dp = new int[s.length()][2];
        for(int i = cItem.length-1; i >=0 ; i--) {
            int before0 = i==cItem.length-1?0:dp[i+1][0];
            int before1 = i==cItem.length-1?0:dp[i+1][1];
            switch (cItem[i]){
                case '0':
                    dp[i][0] = before1;
                    dp[i][1] = before0+1;
                    break;
                case '1':
                    dp[i][0] = before1+1;
                    dp[i][1] = before0;
                    break;
            }
        }
        return getAns(dp, cItem);
    }

    private int getAns(int[][] dp, char[] cItem) {
        int ans = Math.min(dp[0][0], dp[0][1]);
        int before0 = cItem[0] == '0' ? 0 : 1;
        int before1 = cItem[0] == '1' ? 0 : 1;
        for(int i = 1; i< cItem.length; i++){
            boolean needSame = (cItem.length-1-i)%2==0;
            int now0 = getNum(0, dp[i][0],before0,before1,needSame);
            int now1 = getNum(1, dp[i][1],before0,before1,needSame);
            ans = Math.min(ans,Math.min(now0,now1));
            needSame = (i)%2==0;
            if(cItem[i] == '0'){
                if(needSame){
                    before1++;
                }else{
                    before0++;
                }
            }
            if(cItem[i] == '1'){
                if(needSame){
                    before0++;
                }else{
                    before1++;
                }
            }
        }
        return ans;
    }

    private int getNum(int newStart ,int i, int before0, int before1, boolean needSame) {
        int next = newStart == 0? before0: before1;
        if(needSame&&newStart==1){
            next = before0;
        }
        if(needSame&&newStart==0){
            next = before1;
        }
        return i + next;
    }
}
