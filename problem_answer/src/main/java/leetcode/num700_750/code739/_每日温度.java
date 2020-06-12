package leetcode.num700_750.code739;

public class _每日温度 {
    public static void main(String[] args) {

    }

    public int[] dailyTemperatures(int[] T) {
        int[] maxRight = new int[T.length];
        int[] ans = new int[T.length];
        int length = 0;
        for(int a=T.length-1;a>=0;a--){
            while(length>0&&T[maxRight[length-1]]<=T[a]){
                length--;
            }
            ans[a] = length==0?0:a-maxRight[length-1];
            maxRight[length++] = a;
        }
        return ans;
    }
}
