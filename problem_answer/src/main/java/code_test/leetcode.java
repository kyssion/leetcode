package code_test;


public class leetcode {
    public int search(int[] nums, int target) {
        if(nums.length==0){
            return -1;
        }
        return findItem(nums,0,nums.length-1,target);
    }

    private int findItem(int[] nums, int start, int end, int target) {
        if(start==end){
            if(target==nums[start]){
                return start;
            }
            return  -1;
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
