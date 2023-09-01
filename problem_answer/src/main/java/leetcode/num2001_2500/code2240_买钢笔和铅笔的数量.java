package leetcode.num2001_2500;

public class code2240_买钢笔和铅笔的数量 {
    public static void main(String[] args) {
        System.out.println(new code2240_买钢笔和铅笔的数量().waysToBuyPensPencils(
                22, 9,7
        ));
    }
    public long waysToBuyPensPencils(int total, int cost1, int cost2) {
        if (cost1 < cost2){
            int cons = cost1;
            cost1 = cost2;
            cost2 = cons;
        }
        long all = total / cost1;
        long ans = total/cost2+1;
        for (int a=1;a<=all;a++){
            ans = ans + (total- (long) a *cost1)/cost2+1;
        }
        return ans;
    }
}
