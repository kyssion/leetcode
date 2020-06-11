package leetcode.num501_550;

public class code546_移除盒子 {

    public static void main(String[] args) {
//        System.out.println(new code546_移除盒子().removeBoxes(
//                new int[]{
//                        8,6,2,6,6,3,2,3,2,2
//                }
//        ));
        System.out.println(new code546_移除盒子().removeBoxes(
                new int[]{
                        1, 3, 2, 2, 2, 3, 4, 3, 1, 3, 4, 4, 3, 3, 4, 5, 5, 5, 5, 5, 4, 3, 2, 1, 2, 3, 4, 1, 3, 2, 2, 2, 3, 4, 3, 1, 3, 4, 4, 3, 3, 4, 5, 5, 5, 5, 5, 4, 3, 2, 1, 2, 3, 4, 1, 3, 2, 2, 2, 3, 4, 3, 1, 3, 4, 4, 3, 3, 4, 5, 5, 5, 5, 5, 4, 3, 2, 1, 2, 3, 4, 1, 3, 2, 2, 2, 3, 4, 3, 1, 3, 4, 4, 3, 3, 4, 5, 5, 5, 5, 5, 4, 3, 2, 1, 2, 3, 4
                }
        ));
    }
    //从哪里到哪里 , 由几个构成
    int[][][] dp;
    public int removeBoxes(int[] boxes) {
        dp = new int[boxes.length][boxes.length][boxes.length];
        return getMax(boxes,0,boxes.length-1);
    }

    private int getMax(int[] boxes, int start, int end) {
        if(start==end){
            dp[start][end][0] = 1;
            return dp[start][end][0];
        }
        if(start>end){
            return 0;
        }
        int max = 0;
        for(int a=0;a<dp[start][end].length;a++){
            if(dp[start][end][a]!=0){
                max = Math.max(max,dp[start][end][a]);
            }
        }
        if(max!=0){
            return max;
        }
        int index = 0;
        //当前值不和前面组合
        dp[start][end][index] = getMax(boxes,start,end-1)+1;
        max = dp[start][end][index];
        for(int a = end-1;a>=start;a--){
            if(boxes[a]==boxes[end]){
                //计算以a为结束位置的前驱和
                getMax(boxes,start,a);
                //遍历 不同a位置结论的数据更行start-end 不同index的数据
                for(int b=0;b<dp[start][a].length;b++){
                    if(dp[start][a][b]==0){
                        break;
                    }
                    int now = dp[start][a][b] - getNum(b+1)+getNum(b+2)+getMax(boxes,a+1,end-1);
                    dp[start][end][b+1] =Math.max(now,dp[start][end][b+1]);
                    max = Math.max(dp[start][end][b+1],max);
                }
            }
        }
        return max;
    }

    public int getNum(int k){
        return k*k;
    }

    /**
     * 官方的做法和我的不同 , 只不过题解里的是按照后缀数组的方法将这个数据传入的 , 我的方法时 遍历 之前相等的位置  , 记录k个组合的大小选择一个大的更新当前位置
     *
     * 外带进入 , 逻辑其实很清晰的
     *
     * 我的方法其实标准的正向突破
     */
    class Solution {

        public int removeBoxes(int[] boxes) {
            int[][][] dp = new int[100][100][100];
            return calculatePoints(boxes, dp, 0, boxes.length - 1, 0);
        }

        public int calculatePoints(int[] boxes, int[][][] dp, int l, int r, int k) {
            if (l > r) return 0;
            if (dp[l][r][k] != 0) return dp[l][r][k];
            while (r > l && boxes[r] == boxes[r - 1]) {
                r--;
                k++;
            }
            dp[l][r][k] = calculatePoints(boxes, dp, l, r - 1, 0) + (k + 1) * (k + 1);
            for (int i = l; i < r; i++) {
                if (boxes[i] == boxes[r]) {
                    dp[l][r][k] = Math.max(dp[l][r][k], calculatePoints(boxes, dp, l, i, k + 1) + calculatePoints(boxes, dp, i + 1, r - 1, 0));
                }
            }
            return dp[l][r][k];
        }
    }

    class Solution2 {

        public int removeBoxes(int[] boxes) {
            int[][][] dp = new int[100][100][100];
            return calculatePoints(boxes, dp, 0, boxes.length - 1, 0);
        }

        public int calculatePoints(int[] boxes, int[][][] dp, int l, int r, int k) {
            if(l>r){
                return 0;
            }
            if(dp[l][r][k]!=0){
                return dp[l][r][k];
            }

            dp[l][r][k] = calculatePoints(boxes,dp,l,r-1,x(k+1));
            for (int i = l; i < r; i++) {
                if (boxes[i] == boxes[r]) {
                    dp[l][r][k] = Math.max(dp[l][r][k], calculatePoints(boxes, dp, l, i, k + 1) + calculatePoints(boxes, dp, i + 1, r - 1, 0));
                }
            }
            return dp[l][r][k];
        }

        public int x(int a){
            return  a*a;
        }
    }



//    int[][][] dp;
//
//    public int removeBoxes(int[] boxes) {
//        dp = new int[boxes.length][boxes.length][2];
//        initMax(boxes,0,boxes.length-1);
//        return dp[0][boxes.length-1][0];
//    }
//
//    private int initMax(int[] boxes, int start, int end) {
//        if(dp[start][end][0]!=0){
//            return dp[start][end][0];
//        }
//        if(start==end){
//            dp[start][end][0] =1;
//            dp[start][end][1]=1;
//            return 1;
//        }
//        if(start>end){
//            return 0;
//        }
//        initMax(boxes, start, end - 1);
//        dp[start][end][0] = dp[start][end-1][0]+1;
//        dp[start][end][1] = 1;
//        for(int a=end-1;a>=start;a--){
//            if(boxes[a]==boxes[end]) {
//                initMax(boxes,start,a);
//                int beforeMax = dp[start][a][0];
//                int beforeNum = dp[start][a][1];
//                int newNum = beforeMax-beforeNum*beforeNum+(beforeNum+1)*(beforeNum+1)+initMax(boxes,a+1,end-1);
//                if(newNum>dp[start][end][0]){
//                    dp[start][end][0] = newNum;
//                    dp[start][end][1] =beforeNum+1;
//                }
//            }else{
//                initMax(boxes,start,a-1);
//
//            }
//        }
//        return dp[start][end][0];
//    }

    /**
     * 历史很久远了忘了当时咋写的了
     * k = 0-num
     */

//    public int removeBoxes_p(int[] boxes) {
//        dp = new int[boxes.length][boxes.length];
//        int ans= find(boxes,0,boxes.length-1);
//        return ans;
//    }
//
//    private int find(int[] boxes, int start, int end) {
//        if(start>end){
//            return 0;
//        }
//        if(start==end){
//            dp[start][end] = 1;
//            return dp[start][end];
//        }
//        if(dp[start][end]!=0){
//            return dp[start][end];
//        }
//        int max = 0;
//        for(int a=start;a<=end;a++){
//            int l = find(boxes,start,a-1);
//            int index = 1;
//            int right = find(boxes,a+1,end);
//            max = Math.max(max,l+index+right);
//            for(int b=a+1,d=0,bef=a;b<=end;b++){
//                if(boxes[b]==boxes[a]){
//                    index++;
//                    d+=find(boxes, bef+1,b-1);
//                    bef = b;
//                    max = Math.max(max,l+d+find(boxes,b+1,end)+index*index);
//                }
//            }
//        }
//        dp[start][end] = max;
//        return dp[start][end] ;
//    }
}
