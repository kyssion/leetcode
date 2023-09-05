package leetcode_new;

public class code_150 {
    public static void main(String[] args) {
        System.out.println(new code_150().removeElement(new int[]{0,1,2,2,3,0,4,2},2));
    }
    // 合并两个有序数组
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        // 1. 将nums1 后移 n 位
        for(int a=m-1;a>=0;a--){
            nums1[a+n] = nums1[a];
        }
        int start1 = n;
        int start2 = 0;
        int index = 0;
        while(start1<m+n||start2<n){
            if(start1 == m+n || start2 == n){
                while(start2<n){
                    nums1[index++] = nums2[start2++];
                }
                break;
            }
            if(nums1[start1]>=nums2[start2]){
                nums1[index++] = nums2[start2++];
            }else{
                nums1[index++] = nums1[start1++];
            }
        }
        return ;
    }

    public int removeElement(int[] nums, int val) {
        int end = 0;
        int start = 0;
        for (; end < nums.length;end++) {
            nums[start]= nums[end];
            if (nums[start] != val){
                start++;
            }
        }
        return start;
    }
}
