package kyssion.leetcode.code351_400;

import java.lang.reflect.Parameter;
import java.util.HashSet;
import java.util.Set;

public class code365_水壶问题 {

    public static void main(String[] args) {
        System.out.println(new code365_水壶问题().canMeasureWater1(
                104579,
                104593,
                12444));
    }

    /**
     * 仔细研究一下这个的规律其实可以总结成一个公式的
     * 其实如果 x y 是又倍数的情况下如果 z 不是xy 最小公倍数的集合就返回0
     * @param x
     * @param y
     * @param z
     * @return
     */
    public boolean canMeasureWater1(int x, int y, int z) {
        if (z > x + y) {
            return false;
        }
        if (x + y == z) {
            return true;
        }
        if (x == 0 || y == 0) {
            return x == z || y == z;
        }
        if (x == z || y == z) {
            return true;
        }
        if (x > y) {
            int i = x;
            x = y;
            y = i;
        }
        if (x == 1) {
            return true;
        }
        while (y % x != 0) {
            int a = y % x;
            y = x;
            x = a;
        }
        return z % x == 0;
    }

    /**
     * 简单深度搜索超时
     */
    private Set<String> dpSet;

    public boolean canMeasureWater2(int x, int y, int z) {
        dpSet = new HashSet<>();
        return ans(x, 0, y, 0, z);
    }

    private boolean ans(int x, int x1, int y, int y1, int z) {
        //这个地方leetcode 其实是有问题的  如果两杯水中的水数量总和如果是z就认为成功
        if (x1 + y1 == z) {
            return true;
        }
        if (dpSet.contains("" + x + x1 + y + y1)) {
            return false;
        }
        dpSet.add("" + x + x1 + y + y1);
        int xToyX1 = 0;
        int xToyY1;
        int yToxX1;
        int yToxY1 = 0;
        if (y - y1 >= x1) {
            xToyY1 = y1 + x1;
        } else {
            xToyX1 = x1 - (y - y1);
            xToyY1 = y;
        }

        if (x - x1 > y1) {
            yToxX1 = x1 + y1;
        } else {
            yToxX1 = x;
            yToxY1 = y1 - (x - x1);
        }
        return ans(x, 0, y, y1, z) ||
                ans(x, x1, y, 0, z) ||
                ans(x, x, y, y1, z) ||
                ans(x, x1, y, y, z) ||
                ans(x, yToxX1, y, yToxY1, z) ||
                ans(x, xToyX1, y, xToyY1, z);
    }
}
