package leetcode;

import java.util.Arrays;

public class code2563_统计公平数对的数目 {
    public static void main(String[] args) {
        System.out.println(new code2563_统计公平数对的数目().countFairPairs(new int[]{-5,-7,-5,-7,-5},-12,-12));
    }

    // todo 这个index 没啥用 .
    public long countFairPairs(int[] nums, int lower, int upper){
        Arrays.sort(nums);
        int index = 0;
        int left= nums.length-1; int right= nums.length-1;
        long ans = 0;
        while(index<nums.length-1){
            left = Math.max(left, index+1);
            while(left>index&&nums[left]+nums[index]>=lower){
                left--;
            }
            while(right>=left&&nums[right]+nums[index]>upper){
                right--;
            }
            ans = ans + (Math.max(right -left, 0));
            index++;
        }
        return ans;
    }


    // 方法1 : 分治归并排序
    // 方法2 : 线段树
    int[] newArr;
    public long countFairPairsV2(int[] nums, int lower, int upper) {
        newArr = new int[nums.length];
        return countFairPairs(nums,0,nums.length-1,lower,upper);
    }
    public long countFairPairs(int[] nums, int start , int end, int lower, int upper) {
        if(start>=end){
            return 0;
        }
        int mid = (start+end)/2;
        long left = countFairPairs(nums,start,mid,lower,upper);
        long right = countFairPairs(nums,mid+1,end,lower,upper);
        long ans = 0;
        int l1 = start;
        int r1 = end, r2 = end;
        while(l1<=mid){
            // 寻找l1的左边界
            while(r1>mid&& nums[l1]+nums[r1]>=lower){
                r1--;
            }
            while(r2>mid&&nums[l1]+nums[r2]>upper){
                r2--;
            }
            ans = ans + (Math.max(r2 - r1, 0));
            l1++;
        }
        r1 = start;r2 = mid+1;
        int index = 0;
        while(r1<=mid&&r2<=end){
            if(nums[r1]<=nums[r2]){
                newArr[index++] = nums[r1++];
            }else{
                newArr[index++] = nums[r2++];
            }
        }
        while(r1<=mid){
            newArr[index++] = nums[r1++];
        }
        while (r2<=end){
            newArr[index++] = nums[r2++];
        }
        index = 0;
        for (int i = start; i <=end; i++){
            nums[i] = newArr[index++];
        }
        return left+right+ans;
    }
}
