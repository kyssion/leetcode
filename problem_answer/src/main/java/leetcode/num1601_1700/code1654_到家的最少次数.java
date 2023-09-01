package leetcode.num1601_1700;

import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.Queue;
import java.util.Set;

public class code1654_到家的最少次数 {
    public static void main(String[] args) {
//        System.out.println(new code1654_到家的最少次数().minimumJumps(new int[]{14,4,18,1,15},3,15,9));
//        System.out.println(new code1654_到家的最少次数().minimumJumps(new int[]{8,3,16,6,12,20},15,13,11));
        System.out.println(new code1654_到家的最少次数().minimumJumps(
                new int[]{
                        1,6,2,14,5,17,4
                },
                16,9,7
        ));
    }

    // 因为是一直逼近 ， 可以使用配置能力
    private static final int NotGo = 2001*2001;
    public int minimumJumps(int[] forbidden, int a, int b, int x) {
        int bSpeed = b/a+1;
        int bInfo = a*bSpeed - b;
        Set<Integer> status = new HashSet<>();
        for (int j : forbidden){
            status.add(j);
        }
        int[] dp = new int[x+1];
        dp[0] = 1;
        for (int i = 1; i<=x ; i++){
            if (status.contains(i)){
                continue;
            }
            dp[i] = NotGo;
            if(i-a>=0){
                dp[i]= Math.min(dp[i-a]+1,dp[i-a]);
            }
            if (i-bInfo>=0){
                // check 是否在其中
                boolean isCan = true;
                for (int j =1;j<=bSpeed;j++){
                    if (status.contains(i+j*a)){
                        isCan = false;
                        break;
                    }
                }
                if (isCan){
                    dp[i] = Math.min(dp[i-bInfo]+1,dp[i]);
                }
            }
        }
        return dp[x]==NotGo? -1 : dp[x];
    }


        // 广度优先搜索有问题 ， 因为数轴的长度不确定， 所以不能命中 。
    public int minimumJumps4(int[] forbidden, int a, int b, int x) {
        int[] dpRight = new int[4001];
        int[] dpLeft = new int[4001];

        for (int j : forbidden) {
            dpRight[j] = -1;
            dpLeft[j] = -1;
        }
        if (dpRight[a]==-1 || dpLeft[a]==-1){
            return -1;
        }
        // 双队列解决
        Queue<Integer> rightQueue = new ArrayDeque<>();
        Queue<Integer> leftQueue = new ArrayDeque<>();
        rightQueue.add(0);
        int speed = 0;
        while(!rightQueue.isEmpty() || !leftQueue.isEmpty()){
            int rightSize = rightQueue.size();
            int leftSize = leftQueue.size();
            while(rightSize>0 && !rightQueue.isEmpty()){
                int item = rightQueue.poll();
                if (item == x){
                    return speed;
                }
                if(item+a<=4001 && dpRight[item+a]!=-1){
                    rightQueue.add(item+a);
                    dpRight[item+a] = -1;
                }
                if (item-b>0 && dpRight[item-b]!=-1){
                    leftQueue.add(item-b);
                    dpRight[item-b] = -1;
                }
                rightSize --;
            }
            while(leftSize>0 && !leftQueue.isEmpty()){
                int item = leftQueue.poll();
                if (item == x){
                    return speed;
                }
                if(item+a<=4001 && dpLeft[item+a]!=-1){
                    rightQueue.add(item+a);
                    dpLeft[item+a] = -1;
                }
                leftSize --;
            }
            speed++;
        }
        return -1;
    }

    // 深度搜索 - 没有办法 ， 因为深度没有办法覆盖所有的场景 没有考虑场景 ， 不能连续向后跳两次
    public int minimumJumps3(int[] forbidden, int a, int b, int x) {
        int[] dp = new int[2001];
        for (int j : forbidden) {
            dp[j] = -1;
        }
        int[][] next = new int[2001][2001];
        int l = 0;
        int speed = 0;
        next[speed][l++] = 0;
        while(l!=0){
            int nextL = 0;
            while(l>0){
                l--;
                int now = next[speed][l];
                if (now == x){
                    return speed;
                }
                // 11->24(-13)->9(+15)->22(-13)->35(-13)->48(-13)->33(+15)->18(+15)->31(-13)->44(-13)->29(+15)->14(+15)->27(-13)->40(-13)->53(-13)->38(+15)->23(+15)->36(-13)->21(+15)->34(-13)->19(+15)->4(+15)->17(-13)->2(+15)->15(-13)->0(+15)
                if(now+a<=2000&& dp[now+a]!=-1){
                    next[speed+1][nextL++] = now+a;
                    dp[now+a] = -1;
                }
                if (now-b>=0 && dp[now-b]!=-1){
                    next[speed+1][nextL++] = now-b;
                    dp[ now-b] = -1;
                }
            }
            l = nextL;
            speed++;
        }
        return -1;
    }

    // 深度搜索 - 没有办法 ， 因为深度没有办法覆盖所有的场景
    public int minimumJumps2(int[] forbidden, int a, int b, int x) {
        int[] dp = new int[2001];
        for (int j : forbidden) {
            dp[j] = -1;
        }
        return goToJump(dp, a,b,x);
    }

    public int goToJump(int[] dp, int a, int b, int x){
        if (x>=2000|| x<0){
            return Integer.MAX_VALUE;
        }
        if (x==0){
            return 0;
        }
        if (dp[x]!=0){
            return dp[x];
        }
        int left = goToJump(dp,a,b,x-a);
        int right = goToJump(dp,a,b,x+b);
        dp[x] = Math.min(left, right);
        dp[x] = dp[x]==-1?-1: dp[x]+1;
        return dp[x];
    }
}
