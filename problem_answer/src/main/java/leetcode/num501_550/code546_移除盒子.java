package leetcode.num501_550;

public class code546_移除盒子 {

    public static void main(String[] args) {
        System.out.println(new code546_移除盒子().removeBoxes(
                new int[]{
                        1, 3, 2, 2, 2, 3, 4, 3, 1, 3, 4, 4, 3, 3, 4, 5, 5, 5, 5, 5, 4, 3, 2, 1, 2, 3, 4, 1, 3, 2, 2, 2, 3, 4, 3, 1, 3, 4, 4, 3, 3, 4, 5, 5, 5, 5, 5, 4, 3, 2, 1, 2, 3, 4, 1, 3, 2, 2, 2, 3, 4, 3, 1, 3, 4, 4, 3, 3, 4, 5, 5, 5, 5, 5, 4, 3, 2, 1, 2, 3, 4, 1, 3, 2, 2, 2, 3, 4, 3, 1, 3, 4, 4, 3, 3, 4, 5, 5, 5, 5, 5, 4, 3, 2, 1, 2, 3, 4
                }
        ));
    }

    /**
     * k = 0-num
     */
    int[][] dp;

    public int removeBoxes(int[] boxes) {
        dp = new int[boxes.length][boxes.length];
        int ans = find(boxes, 0, boxes.length - 1, -1, 0);
        return ans;
    }


    int[][] dp;
    public int removeBoxes(int[] boxes) {
        dp = new int[boxes.length][boxes.length];
        int ans= find(boxes,0,boxes.length-1);
        return ans;
    }

    private int find(int[] boxes, int start, int end) {
        if(start>end){
            return 0;
        }
        if(start==end){
            dp[start][end] = 1;
            return dp[start][end];
        }
        if(dp[start][end]!=0){
            return dp[start][end];
        }
        int max = 0;
        for(int a=start;a<=end;a++){
            int l = find(boxes,start,a-1);
            int index = 1;
            int right = find(boxes,a+1,end);
            max = Math.max(max,l+index+right);
            for(int b=a+1,d=0,bef=a;b<=end;b++){
                if(boxes[b]==boxes[a]){
                    index++;
                    d+=find(boxes, bef+1,b-1);
                    bef = b;
                    max = Math.max(max,l+d+find(boxes,b+1,end)+index*index);
                }
            }
        }
        dp[start][end] = max;
        return dp[start][end] ;
    }
}
