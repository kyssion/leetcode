package leetcode;

public class code2929_给小朋友们分糖果2 {
    public static void main(String[] args) {
        System.out.println(new code2929_给小朋友们分糖果2().distributeCandies(
                1,10
        ));
    }
    public long distributeCandies(int n, int limit) {
        long left = Math.max(0, n-2*limit);
        if(left>limit){
            return 0;
        }
        long ans = 0;
        while(left<=limit&&left<=n){
            ans =ans+getAns(n-left,limit);
            left++;
        }
        return ans;
    }

    private long getAns(long l, long limit) {
        if(l>limit*2){
            return 0;
        }
        long left = Math.max(l-limit,0);
        if(left==0){
            return 1+l;
        }
        return 1+(limit-left);
    }

}
