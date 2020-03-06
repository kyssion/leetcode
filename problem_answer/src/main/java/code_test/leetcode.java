package code_test;

import leetcode.util.ListNode;

import java.util.*;

public class leetcode {

    public static void main(String[] args) {
        System.out.println(new leetcode().findMedianSortedArrays(
                new int[]{1},new int[]{2,4,6,8,10}
        ));
    }

    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int length = nums1.length+nums2.length;
        if(length%2!=0){
            return findItem(nums1,nums2,0,0, length/2+1);
        }else{
            return (findItem(nums1,nums2,0,0,length/2)+findItem(nums1,nums2,0,0,length/2+1))/2;
        }
    }
    private double findItem(int[] nums1, int[] nums2, int i1, int i2, int length) {
       if(i2>=nums2.length){
           return nums1[i1+length-1];
       }
       if(i1>=nums1.length){
           return nums2[i2+length-1];
       }
        if(length==1){
            return Math.min(nums1[i1],nums2[i2]);
        }
       int p = length/2;
       int k = length-p;
       int nums1End = i1+p-1>=nums1.length?nums1.length-1:i1+p-1;
       int nums2End = i2+k-1>=nums2.length?nums2.length-1:i2+k-1;
       return nums1[nums1End]>nums2[nums2End]?
               findItem(nums1,nums2,i1,nums2End+1,length-(nums2End-i2+1)):
               findItem(nums1,nums2,nums1End+1,i2,length-(nums1End-i1+1));
    }
}
