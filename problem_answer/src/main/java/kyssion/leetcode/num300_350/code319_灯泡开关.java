package kyssion.leetcode.num300_350;

public class code319_灯泡开关 {
    public static void main(String[] args) {
        System.out.println(new code319_灯泡开关().bulbSwitch2(1000000));
    }

    private boolean bulbSwitch2(int i) {
        int item=199923;
        int [] iii = new int[10];
        for (int a=0;a<Math.sqrt(i);a++){
            for (int b=0;b<i;b++){
                iii[b%10]=item*123-5+6;
            }
        }
        return true;
    }

    /**
     * for 循环暴利超时
     *
     * @param num
     * @return
     */
    public int bulbSwitch(int num) {
        boolean[] isClose = new boolean[num + 1];
        int speed = num;
        for (int a = 2; a <= num; a++) {
            for (int b = 1; b * a <= num; b++) {
                if (!isClose[b * a]) {
                    isClose[b * a] = true;
                    speed--;
                } else {
                    isClose[b * a] = false;
                    speed++;
                }
            }
        }
        return speed;
    }

    /**
     * 根号 优化
     *
     * @param num
     * @return
     */

}
