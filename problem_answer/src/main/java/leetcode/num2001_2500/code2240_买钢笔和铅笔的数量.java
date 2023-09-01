package leetcode.num2001_2500;

public class code2240_买钢笔和铅笔的数量 {
    public static void main(String[] args) {
        System.out.println(new code2240_买钢笔和铅笔的数量().waysToBuyPensPencils(
                22, 9,7
        ));
    }

    // 9 4 3



    // (total-n*cost1)
    // 0 = (total-n*cost1) /cost2 +1 ; =4  total/const2 -n* cost1/cost2 -1/9 +1 = 4
    // 1 =  3- 1*1+1 = 3
    // 2 = 5/ 7 +1 = 1
    // all = 7
    // 层数 = 22/9 = 2
    //
    // 2*3-3*1 +2 + 4

    // k* cost2 + z >= (n*cost1 - 2)/cost1
    public long waysToBuyPensPencils(int total, int cost1, int cost2) {
        if (cost1 < cost2){
            int cons = cost1;
            cost1 = cost2;
            cost2 = cons;
        }
//        int all = total/cost1; // 20/10 + 1 = 3
//        int n = (1+all)*all/2;
//        int total_cost2 = total/cost2; // 20/5 = 4
//        int cost1_cost2= cost1/cost2; // 10/5 = 2
//        return (long) all * total_cost2 - (long) n *cost1_cost2+ all + total_cost2+1;

        long all = total / cost1;
        long ans = total/cost2+1;
        for (int a=1;a<=all;a++){
            ans = ans + (total- (long) a *cost1)/cost2+1;
        }
        return ans;
    }
}
