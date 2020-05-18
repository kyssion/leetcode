package leetcode.num251_300;

public class code256_粉刷房子 {
    public int minCost(int[][] costs) {
        if(costs.length==0){
            return 0;
        }
        for(int a=1;a<costs.length;a++){
            costs[a][0] = costs[a][0]+Math.min(costs[a-1][1],costs[a-1][2]);
            costs[a][1] = costs[a][1]+Math.min(costs[a-1][0],costs[a-1][2]);
            costs[a][2] = costs[a][2]+Math.min(costs[a-1][0],costs[a-1][1]);
        }
        return Math.min(costs[costs.length-1][0],Math.min(costs[costs.length-1][1],costs[costs.length-1][2]));
    }
}
