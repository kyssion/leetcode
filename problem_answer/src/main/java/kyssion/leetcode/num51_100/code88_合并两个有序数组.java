package kyssion.leetcode.num51_100;

import java.util.Arrays;

public class code88_合并两个有序数组 {
    public static void main(String[] args) {

    }

    public void merge(int[] nums1, int m, int[] nums2, int n) {
        if (m == 0 || n == 0) {
            return;
        }
        int[] arr1;
        if (nums1[m - 1] < nums2[n - 1]) {
            arr1 = nums1;
            nums1 = nums2;
            nums2 = arr1;
        }
        arr1 = Arrays.copyOf(nums1, m);
        int i = 0;
        int j = 0;
        int index = 0;
        while (j < n) {
            if (arr1[i] >= nums2[j]) {
                nums1[index] = nums2[j];
                j++;
            } else {
                nums1[index] = arr1[i];
                i++;
            }
            index++;
        }

        while (i < m) {
            nums1[index] = nums1[i];
            i++;
        }
    }


    public void exchange(int[] arr, int s, int n) {
        int a = arr[s];
        arr[s] = arr[n];
        arr[n] = s;
    }

}
