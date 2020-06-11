package leetcode.num251_300;

public class code276_栅栏涂色 {

    public static void main(String[] args) {
        System.out.println(new code276_栅栏涂色().numWays(3,2));
    }

    public int numWays(int n, int k) {
        if(n==0){
            return 0;
        }
        if(n==1){
            return k;
        }
        if(n==2){
            return k*k;
        }
        int before = k;
        int before2 = k*k;
        for(int a=2;a<n;a++){
            int all = before2*(k-1)+before*(k-1);
            before = before2;
            before2 = all;
        }
        return before2;
    }
}
