package leetcode.num1400_1500;

public class code1444_切披萨的方案数 {
    int[][][] dp;
    int[][] allNUm;
    public int ways(String[] pizza, int k) {
        if(pizza.length==0){
            return 0;
        }
        allNUm = new int[pizza.length][pizza[0].length()];
        for(int a=0;a<pizza.length;a++){
            for(int b=0;a<pizza[b].length();b++){
                int before = b==0?0:allNUm[a][b-1];
                if(a==0){
                    allNUm[a][b] = pizza[a].charAt(b)=='A'?before+1:before;
                }else{
                    int before2 = allNUm[a-1][b];
                    allNUm[a][b] =   (pizza[a].charAt(b)=='A'?1:0)+before+before2-(b==0?0:allNUm[a-1][b-1]);
                }
            }
        }
        dp = new int[pizza.length][pizza[0].length()][k];
        return getAns(pizza,0,0,k-1);
    }

    private int getAns(String[] pizza, int i, int j, int k) {
        if(k==0){
            dp[i][j][k] = 1;
            return 1;
        }
        if(dp[i][j][k]!=0){
            return dp[i][j][k];
        }

        //横切
        int all = 0;
        for(int a=i;a<pizza.length;a++){
            if(canJ(i,j,a,pizza[0].length()-1)&&canJ(a+1,j,pizza.length,pizza[0].length())){
                int next = getAns(pizza,a+1,j,k-1);
                if(next!=-1){
                    all+=next;
                }
            }
        }
        // 竖切
        for(int a=i;a<pizza[0].length();a++){
            if(canJ(i,j,pizza.length-1,a)&&canJ(a+1,j,pizza.length-1,pizza[a].length()-1)){
                int next = getAns(pizza,i,a+1,k-1);
                if(next!=-1){
                    all+=next;
                }
            }
        }
        dp[i][j][k] =all==0? -1:all;
        return  dp[i][j][k];
    }

    public boolean canJ(int i,int j , int p, int q){
        return true;
    }

}
