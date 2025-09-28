package leetcode.num1500_1600;

import java.util.Arrays;
import java.util.List;

public class code1599_经营摩天轮的最大利润 {

    public static void main(String[] args) {
        code1599_经营摩天轮的最大利润 solution = new code1599_经营摩天轮的最大利润();
        
        // 测试三角形最小路径和
        System.out.println("=== 三角形最小路径和测试 ===");
        
        // 示例1: triangle = [[2],[3,4],[6,5,7],[4,1,8,3]]
        List<List<Integer>> triangle1 = Arrays.asList(
            Arrays.asList(2),
            Arrays.asList(3, 4),
            Arrays.asList(6, 5, 7),
            Arrays.asList(4, 1, 8, 3)
        );
        int result1 = solution.minimumTotal(triangle1);
        System.out.println("示例1结果: " + result1 + " (期望: 11)");
        
        // 示例2: triangle = [[-10]]
        List<List<Integer>> triangle2 = Arrays.asList(
            Arrays.asList(-10)
        );
        int result2 = solution.minimumTotal(triangle2);
        System.out.println("示例2结果: " + result2 + " (期望: -10)");
        
        // 额外测试用例
        List<List<Integer>> triangle3 = Arrays.asList(
            Arrays.asList(1),
            Arrays.asList(2, 3),
            Arrays.asList(4, 5, 6)
        );
        int result3 = solution.minimumTotal(triangle3);
        System.out.println("额外测试结果: " + result3 + " (期望: 7, 路径: 1->2->4)");
        
        System.out.println();
        
        // 原来的摩天轮测试
        System.out.println("=== 摩天轮最大利润测试 ===");
        System.out.println(solution.minOperationsMaxProfit(new int[]{8,3},5,6));
    }

    // 看错题了, 这个我算了价格

    public int minOperationsMaxProfit(int[] customers, int boardingCost, int runningCost) {
        int beforeUser = 0; // 剩下的游客
        int maxProfix = 0;// 最大利润
        int beforeProfix = 0;
        for (int a=0;a<customers.length;a++){
            int reNumNow = 1;int userNow = beforeUser+customers[a];
            if(userNow>4){
                reNumNow = (beforeUser+customers[a])/4;
                beforeUser = (beforeUser+customers[a])%4;
                userNow = reNumNow*4;
            }else{
                beforeUser = 0;
            }
            beforeProfix =beforeProfix+ userNow * boardingCost - runningCost*reNumNow;
            maxProfix = Math.max(beforeProfix, maxProfix);
        }
        return maxProfix<=0? -1: maxProfix;
    }

    /**
     * 三角形最小路径和 - LeetCode 120
     * 使用动态规划，自底向上的方法
     * 时间复杂度：O(n^2)，空间复杂度：O(n)
     */
    public int minimumTotal(List<List<Integer>> triangle) {
        int n = triangle.size();
        // 使用一维数组存储当前行的最小路径和
        int[] dp = new int[n];
        
        // 初始化最后一行
        List<Integer> lastRow = triangle.get(n - 1);
        for (int i = 0; i < n; i++) {
            dp[i] = lastRow.get(i);
        }
        
        // 从倒数第二行开始，自底向上计算
        for (int i = n - 2; i >= 0; i--) {
            List<Integer> currentRow = triangle.get(i);
            for (int j = 0; j <= i; j++) {
                // 当前位置的最小路径和 = 当前值 + min(下一行相邻两个位置的最小路径和)
                dp[j] = currentRow.get(j) + Math.min(dp[j], dp[j + 1]);
            }
        }
        
        return dp[0];
    }
}
