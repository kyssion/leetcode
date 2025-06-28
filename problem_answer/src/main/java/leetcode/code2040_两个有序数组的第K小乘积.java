package leetcode;

public class code2040_两个有序数组的第K小乘积 {
    public static void main(String[] args) {
//        System.out.println(new code2040_两个有序数组的第K小乘积().kthSmallestProduct(
//                new int[]{-4,-2,0,3},new int[]{2,3},6
//        ));
    }
//    public long kthSmallestProduct(int[] nums1, int[] nums2, long k) {
//        long ans = 0;
//        long left = (long) nums1[0] *nums2[0];
//        long right = (long) nums1[nums1.length - 1] *nums2[nums2.length-1];
//        while(left<=right){
//            ans = (left+right)/2;
//            long hasK = getMinNum(ans, nums1,nums2);
//            if(hasK == k){
//                return ans;
//            }else if(hasK>k){
//                right = ans-1;
//            }else{
//                left = ans +1;
//            }
//        }
//        return ans;
//    }
//
//    private long getMinNum(long ans, int[] nums1, int[] nums2) {
//        long ansNum = 0;
//        if(ans == 0){
//            for(int i = 0;i<nums1.length;i++){
//                if(nums1[i] == 0){
//                    ansNum+=nums2.length;
//                }else if(nums1[i]<0){
//                    ansNum+=findAnsNum(0,nums2);
//                }else{
//                    ansNum+=findAnsNum(0,nums2);
//                }
//            }
//            return ans;
//        }
//        for(int i = 0;i<nums1.length;i++){
//            long needToFind = ans/nums1[i];
//            ansNum+=findAnsNum(needToFind,nums2);
//        }
//        return ansNum;
//    }
//
//    private long findAnsNum(long needToFind, int[] nums2,boolean bigOrSmall) {
//        int left = 0;
//        int right = nums2.length;
//        while(left<right){
//            int mid = (left+right)/2;
//            if(nums2[mid]==needToFind){
//                return mid+1;
//            }else if(nums2[mid]>needToFind){
//                right = mid-1;
//            }else{
//                left = mid+1;
//            }
//        }
//        return left;
//    }



}
