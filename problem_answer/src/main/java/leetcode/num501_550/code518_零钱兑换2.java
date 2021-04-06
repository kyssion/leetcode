package leetcode.num501_550;

public class code518_零钱兑换2 {

    public static void main(String[] args) {
        System.out.println(new code518_零钱兑换2().change(0,new int[]{

        }));
    }

    public int change(int amount, int[] coins) {
        int[]times = new int[amount+1];
        times[0] = 1;
        for (int coin : coins) {
            for (int b = 0; b <= amount; b++) {
                if (b < coin) {
                    continue;
                }
                times[b] = times[b] + ( times[b - coin]);
            }
        }
        return times[amount];
    }
}
