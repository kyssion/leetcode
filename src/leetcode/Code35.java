package leetcode;

public class Code35 {
    public static void main(String[] args) {
        System.out.println(new Code35().searchInsert(new int[]{1, 3, 5, 6}, 2));
    }

    public int searchInsert(int[] nums, int target) {
        return find(nums, 0, nums.length - 1, target);
    }

    public int find(int[] nums, int start, int end, int taget) {
        if (start > end) {
            if (taget < nums[start] && taget < nums[end]) {
                return end - 1;
            } else if (taget < nums[start] && taget > nums[end]) {
                return start - 1;
            } else if(taget > nums[start]){
                return start+1;
            }
        }
        int index = nums[(start + end) / 2];
        if (index > taget) {
            return find(nums, start, (start + end) / 2 - 1, taget);
        } else if (index < taget) {
            return find(nums, (start + end) / 2 + 1, end, taget);
        } else {
            return (start + end) / 2;
        }
    }
}
