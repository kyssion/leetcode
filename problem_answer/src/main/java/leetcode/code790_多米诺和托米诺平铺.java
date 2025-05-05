package leetcode;

public class code790_多米诺和托米诺平铺 {

    public static void main(String[] args) {
        System.out.println(new code790_多米诺和托米诺平铺().numTilings(4));
    }

    int mod = 1000000007;
    public int numTilings(int n) {
        if(n<=2){
            return n;
        }
        int[] fill = new int[n+1];
        int[] notFill = new int[n+1];
        fill[1] = 1;
        fill[2] = 2;
        notFill[1] = 0;
        notFill[2] = 2;
        for(int a=3;a<=n;a++){
            fill[a] = ((fill[a-1]+fill[a-2])%mod+notFill[a-1])%mod;
            notFill[a] = ((fill[a-2]*2)%mod+notFill[a-1])%mod;
        }
        return fill[n];
    }
}
