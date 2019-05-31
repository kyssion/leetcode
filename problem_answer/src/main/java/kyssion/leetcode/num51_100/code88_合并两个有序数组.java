package kyssion.leetcode.num51_100;

public class code88_合并两个有序数组 {
    public static void main(String[] args) {

    }

    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int start = m;
        int end = m;
        int i = 0;
        int j = 0;
        int allLength = m + n;

        //right = (end-m)%n+m;
        while (end - start + m < allLength) {
            exchange(nums1, (end-m)%n+m, i);
            end++;
            if (nums1[start] > nums2[j]) {
                nums1[i] = nums2[j];
                i++;
                j++;
            } else {
                nums1[i] = nums1[start];
                start++;
                i++;
            }
        }
    }

    public void exchange(int[] arr, int s, int n) {
        int a = arr[s];
        arr[s] = arr[n];
        arr[n] = s;
    }

}
