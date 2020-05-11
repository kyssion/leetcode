package leetcode.num251_300;

public class code265_粉刷房子2 {

    public static void main(String[] args) {
        System.out.println(new code265_粉刷房子2().minCostII(
                new int[][]{
                        {1,5,3},{2,9,4}
                }
        ));
    }

    public int minCostII(int[][] costs) {
        if(costs.length==0){
            return 0;
        }
        for (int a=1;a<costs.length;a++){
            int i1 = findMin(costs,a-1,-1);
            int i2 = findMin(costs,a-1,i1);
            for (int b=0;b<costs[a].length;b++){
                if(i1!=b){
                    costs[a][b] = costs[a][b]+costs[a-1][i1];
                }else{
                    costs[a][b] = costs[a][b]+costs[a-1][i2];
                }
            }
        }
        return costs[costs.length-1][findMin(costs,costs.length-1,-1)];
    }

    public int findMin(int[][] costs,int line,int ext){
        int max = Integer.MAX_VALUE;
        int maxIndex=0;
        for (int a=0;a<costs[line].length;a++){
            if(a==ext){
                continue;
            }
            if(costs[line][a]<max){
                maxIndex = a;
                max = costs[line][a];
            }
        }
        return maxIndex;
    }
}
