package leetcode.num1100_1150;

public class code1103_分糖果2 {

    public static void main(String[] args) {
        System.out.println(new code1103_分糖果2().distributeCandies(25,4));
    }

    public int[] distributeCandies(int candies, int num_people) {
        int time = (int) ((-1+Math.sqrt(1+4*2*candies))/2);//总量
        int base = time/num_people;//轮数
        int oneTimesNum = time>=num_people?((1+num_people)*num_people)/2:0;//超过一轮叠加数
        int end = candies-((oneTimesNum+base*oneTimesNum)*base)/2;//剩余可分配数量
        int[] ans = new int[num_people];
        for (int a=0;a<num_people;a++){
            int item = base*num_people;
            ans[a] = base*(a+1)+((base*oneTimesNum)*(base-1))/2;
            if(end>=(a+1)+item){
                ans[a]+=(a+1)+item;
                end -= (a+1)+item;
            }else{
                ans[a]+=end;
                end=0;
            }
        }
        return ans;
    }
}
