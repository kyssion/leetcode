package leetcode.num451_500;

import leetcode.util.ShowUtil;

import java.util.PriorityQueue;

public class code480_滑动窗口中位数 {

    public static void main(String[] args) {
        double[] ans = new code480_滑动窗口中位数().medianSlidingWindow(new int[]{
                1,3,-1,-3,5,3,6,7
        },3);
        System.out.println(ans);
    }

    /**
     * 卡浮点数了.... .....
     * @param nums
     * @param k
     * @return
     */
        public double[] medianSlidingWindow(int[] nums, int k) {
            double[] ans = new double[nums.length-k+1];
            if(nums.length==0||k==0){
                return new double[0];
            }
            PriorityQueue<Double> left = new PriorityQueue<>((one,two)-> (int)(two-one));
            PriorityQueue<Double> right = new PriorityQueue<>();
            boolean isDouble = k%2==0;
            int start = 0;
            for (int a=0;a<nums.length;a++){
                if(a>=k){
                    double lnum = left.isEmpty()?0:left.peek();
                    if(lnum>=nums[start-1]){
                        left.remove((double)nums[start-1]);
                    }else{
                        right.remove((double)nums[start-1]);
                    }
                }
                left.add((double) nums[a]);
                if(left.size()>right.size()+1){
                    right.add(left.poll());
                }
                if (!left.isEmpty()&&!right.isEmpty()&&left.peek()>right.peek()){
                    double max = left.poll();
                    right.add(max);
                    left.add(right.poll());
                }
                if(a+1>=k){
                    ans[start++] = isDouble?((left.isEmpty()?0:(double)left.peek())/2.0+(right.isEmpty()?0:(double)right.peek()/2.0)):left.isEmpty()?0:left.peek();
                }
            }
            return ans;
        }
}
