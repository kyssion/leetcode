package leetcode.num151_200;

public class code154_旋转数组中的最小值2 {

    public static void main(String[] args) {
        System.out.println(new code154_旋转数组中的最小值2().findMin(
                new int[]{
                        1,3,5
                }
        ));
    }

    public int findMin(int[] nums) {
        return findItem(0, nums.length - 1, nums);
    }

    public int findItem(int start, int end, int[] nums) {
        if (start == end||start==end-1) {
            return Math.min(nums[start],nums[end]);
        }
        int midle = (start + end) >> 1;
        if (nums[midle] >= nums[start] && nums[midle] > nums[end]) {
            return findItem(midle, end, nums);
        } else if (nums[midle] < nums[start] && nums[midle] <= nums[end]) {
            return findItem(start, midle, nums);
        } else if(nums[midle] > nums[start] && nums[midle] == nums[end] || nums[midle]==nums[start]&&nums[midle] < nums[end]) {
            return findItem(start, midle, nums);
        } else if(nums[midle]==nums[start]&&nums[midle]==nums[end]){
            int min = Integer.MAX_VALUE;
            while(start<=end){
                min = Math.min(nums[start],min);
                start++;
            }
            return min;
        } else{
            return nums[start];
        }
    }

    // 这个是非常标准的二分思维
    public int find(int[] a, int left, int right) {
        while (left != right && a[left] == a[right]) {
            left++;
        }
        if (left == right) {
            return a[left];
        }
        if (left + 1 == right) {
            return Math.min(a[left], a[right]);
        }
        int mid = (left +  right) / 2;
        int minLeft, minRight;

        if (a[mid] >= a[left]) {
            minLeft = a[left];
            minRight = find(a, mid + 1, right);
        } else {
            minLeft = find(a, left,  mid - 1);
            minRight = a[mid];
        }
        return Math.min(minLeft, minRight);
    }

    //这个写法6 其实不要局限与二分的思维
    public int findMin2(int[] nums) {
        int left = 0, right = nums.length - 1;
        while (left < right) {
            int mid = (left + right) / 2;
            if (nums[mid] > nums[right]) left = mid + 1;
            else if (nums[mid] < nums[right]) right = mid;
            else right = right - 1;
        }
        return nums[left];
    }
}
