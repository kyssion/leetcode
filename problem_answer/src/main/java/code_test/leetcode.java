package code_test;



public class leetcode {

    public static void main(String[] args) {
        System.out.println( new leetcode().findMaxAverage(
                new int[]{
                        1,12,-5,-6,50,3
                },4
        ));
    }

    public double findMaxAverage(int[] nums, int k){
        double all = 0;
        for (int a=0;a<k;a++){
            all+= nums[a];
        }
        double six = all/k;
        for (int a=k;a<nums.length;a++){
            double now = all - nums[a-k]+nums[a];
            six = Math.max(six,now/k);
            all = now;
        }
        return six;
    }

}
