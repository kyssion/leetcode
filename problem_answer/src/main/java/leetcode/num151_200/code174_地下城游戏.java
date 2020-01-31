package leetcode.num151_200;

public class code174_地下城游戏 {

    public static void main(String[] args) {
        System.out.println(new code174_地下城游戏().calculateMinimumHP(
                new int[][]{
                        {-3,333,-2,-3,333},
                        {383,555,-5,-10,-18},
                        {-123,-123,-123,-123,-599},
                        {83,555,-35,-170,-18}
                }
        ));
        System.out.println(new code174_地下城游戏().calculateMinimumHP(
                new int[][]{
                        {1,-3,3},{0,-2,0},{-3,-3,-3}
                }
        ));
        System.out.println(new code174_地下城游戏().calculateMinimumHP(
                new int[][]{
                        {-2,-3,3},{-5,-10,1},{10,30,-5}
                }
        ));

        System.out.println(new code174_地下城游戏().calculateMinimumHP(
                new int[][]{
                        {1,-2,3},{2,-2,-2}
                }
        ));
    }

    /**
     * 其实还是一种理解吧 ，  这题的正向dp不可解决的需要逆向化
     * 思路从，到最后一位所需要的最小值转化成 从当前出发到做后所需要的最小值，然后就可解了
     * @param dungeon
     * @return
     */
    public int calculateMinimumHP(int[][] dungeon) {
        if (dungeon.length == 0 || dungeon[0].length == 0) {
            return 1;
        }
        for (int a = dungeon.length - 1; a >= 0; a--) {
            for (int b = dungeon[a].length - 1; b >= 0; b--) {
                if (a == dungeon.length - 1) {
                    if (b != dungeon[a].length - 1) {
                        dungeon[a][b] = dungeon[a][b] + dungeon[a][b + 1];
                    }
                } else {
                    if (b == dungeon[a].length - 1) {
                        dungeon[a][b] = dungeon[a][b] + dungeon[a + 1][b];
                    } else {
                        dungeon[a][b] = Math.max(dungeon[a][b] + dungeon[a + 1][b], dungeon[a][b] + dungeon[a][b + 1]);
                    }
                }
                if(dungeon[a][b]>0){
                    dungeon[a][b]=0;
                }
            }
        }
        return dungeon[0][0] >= 0 ? 1 : Math.abs(dungeon[0][0]) + 1;
    }
}
