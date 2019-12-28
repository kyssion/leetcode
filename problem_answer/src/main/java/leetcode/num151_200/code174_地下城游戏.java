package leetcode.num151_200;

public class code174_地下城游戏 {

    public static void main(String[] args) {
        System.out.println(new code174_地下城游戏().calculateMinimumHP(
                new int[][]{
                        {3,-20,30},
                        {-3,4,0}
                }
        ));
    }
    public int calculateMinimumHP(int[][] dungeon) {
        if (dungeon.length == 0 || dungeon[0].length == 0) {
            return 1;
        }
        int[] beforeLive = new int[dungeon[0].length];
        int[] nowLiveHas = new int[dungeon[0].length];
        beforeLive[0] = dungeon[0][0] <= 0 ? Math.abs(dungeon[0][0]) + 1 : 1;
        nowLiveHas[0] =  dungeon[0][0] <= 0 ? 1:dungeon[0][0]+1;
        for (int a = 1; a < dungeon[0].length; a++) {
            if (dungeon[0][a] >= 0) {
                beforeLive[a] = beforeLive[a - 1];
                nowLiveHas[a] = nowLiveHas[a - 1] + dungeon[0][a];
            } else {
                int change = nowLiveHas[a - 1] + dungeon[0][a];
                beforeLive[a] = change <= 0 ? beforeLive[a-1] - change + 1 : beforeLive[a-1];
                nowLiveHas[a] = change <= 0 ? 1 : change;
            }
        }
        for (int a = 1; a < dungeon.length; a++) {
            for (int b = 0; b < dungeon[a].length; b++) {
                if (dungeon[a][b] >= 0) {
                    if (b == 0) {
                        nowLiveHas[b] = nowLiveHas[b] + dungeon[a][b];
                    } else {
                        if (beforeLive[b - 1] < beforeLive[b]) {
                            beforeLive[b] = beforeLive[b - 1];
                            nowLiveHas[b] = nowLiveHas[b - 1] + dungeon[a][b];
                        } else if (beforeLive[b - 1] > beforeLive[b]) {
                            nowLiveHas[b] = nowLiveHas[b] + dungeon[a][b];
                        } else {
                            nowLiveHas[b] = Math.max(nowLiveHas[b], nowLiveHas[b - 1]) + dungeon[a][b];
                        }
                    }
                } else {
                    if (b == 0) {
                        int change = nowLiveHas[b] + dungeon[a][b];
                        beforeLive[b] = change <= 0 ? beforeLive[b] - change + 1 : beforeLive[b];
                        nowLiveHas[b] = change <= 0 ? 1 : change;
                    } else {
                        int leftChange = nowLiveHas[b - 1] + dungeon[a][b];
                        int topChange = nowLiveHas[b] + dungeon[a][b];
                        int leftBeforeLive = leftChange <= 0 ? beforeLive[b - 1] - leftChange + 1 : beforeLive[b - 1];
                        int leftNowLive = leftChange <= 0 ? 1 : leftChange;
                        int topBeforeLive = topChange <= 0 ? beforeLive[b] - topChange + 1 : beforeLive[b];
                        int topNowlive = topChange <= 0 ? 1 : topChange;
                        if (leftBeforeLive < topBeforeLive) {
                            beforeLive[b] = leftBeforeLive;
                            nowLiveHas[b] = leftNowLive;
                        } else if (leftBeforeLive > topBeforeLive) {
                            beforeLive[b] = topBeforeLive;
                            nowLiveHas[b] = topNowlive;
                        } else {
                            nowLiveHas[b] = Math.max(topNowlive, leftNowLive);
                        }
                    }
                }
            }
        }
        return beforeLive[beforeLive.length - 1];
    }
}
