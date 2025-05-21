package leetcode;

public class code3356_零数组变换2 {
    public static void main(String[] args) {
        System.out.println(new code3356_零数组变换2().minZeroArray(
                new int[]{0,10},
                new int[][]{
                        {0,1,2},{0,0,2},{0,1,2},{1,1,4},{0,1,3},{1,1,4},
                }
        ));
    }
    public int minZeroArray(int[] nums, int[][] queries) {
        int[] step = new int[nums.length+1];
        int index = 0;
        for (int a=0,p=0;a<nums.length;a++){
            p+=step[a];
            while(nums[a]>p&&index<queries.length){
                int leftIndex = queries[index][0];
                int rightIndex = queries[index][1];
                int num = queries[index][2];
                if(a>=leftIndex&&a<=rightIndex){
                    p+=num;
                }
                step[leftIndex]+=num;
                step[rightIndex+1]-=num;
                index++;
            }
            if(nums[a]>p){
                return -1;
            }
        }
        return index;
    }
}
