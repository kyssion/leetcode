package leetcode.num1_50;

public class code33_搜索旋转排序数组 {

    public static void main(String[] args) {
        System.out.println(new code33_搜索旋转排序数组().search(new int[]{
                4,5,6,7,0,1,2
        },5));
    }

    /**
     * 这一道题目其实很简单的
     * 其实就是一种策略,知道了截断点和重点的位置关系,分别执行不同的策略就能解决这个问题了
     * @param nums
     * @param target
     * @return
     */
    public int search(int[] nums, int target) {
        if(nums.length==0){
            return -1;
        }
        return findItem(nums,0,nums.length-1,target);
    }

    private int findItem(int[] nums, int start, int end, int target) {
        if(start==end){
            return  nums[start]==target?start:-1;
        }
        int middle = (start+end)>>1;
        if(target==nums[middle]){
            return middle;
        }
        // 中点在后面
        if(nums[middle]>=nums[start]){
            if(nums[middle]>target){
                int index = findItem(nums,start,middle,target);
                if(index!=-1){
                    return index;
                }
            }
            return findItem(nums,middle+1,end,target);
        }else{
            if(nums[middle]<target){
                int index = findItem(nums,middle+1,end,target);
                if(index!=-1){
                    return index;
                }
            } return findItem(nums,start,middle,target);
        }
    }
}

