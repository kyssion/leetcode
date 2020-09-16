package leetcode.num101_150;

import java.util.HashMap;
import java.util.Map;

public class code149_直线上最多的点 {

    /**
     *
     */

    /**
     * On^3 竟然是最快的
     * @param points
     * @return
     */
    public int maxPoints(int[][] points) {
        int len = points.length;
        if (len <= 2) {
            return len;
        }
        int ans = 0;
        for (int i = 0; i < len; i++) {
            // 优化
            if (len - i <= ans) {
                break;
            }
            // 记录重复的点和当前最大数量
            int x1 = points[i][0];
            int y1 = points[i][1];
            int curMax = 2;
            for (int j = i + 1 ; j < len; j++) {
                // 优化
                if (len - j + curMax <= ans) {
                    break;
                }
                int x2 = points[j][0];
                int y2 = points[j][1];
                if (x1 == x2 && y1 == y2) {
                    continue;
                }
                // 如果有重复的点
                for (int k = j + 1; k < len; k++) {
                    // 优化
                    if(len - k + curMax <= ans) {
                        break;
                    }
                    int x3 = points[k][0];
                    int y3 = points[k][1];
                    // 求除法斜率改为求乘法
                    if ((long)(y2 - y1) * (x3 - x2) == (long)(y3 - y2) * (x2 - x1)) {
                        curMax++;
                    }
                }
                ans = Math.max(ans, curMax);
                curMax = 2;
            }
        }
        return ans;
    }
}
