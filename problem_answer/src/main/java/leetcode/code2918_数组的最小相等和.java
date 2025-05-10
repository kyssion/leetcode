package leetcode;

public class code2918_数组的最小相等和 {
    public static void main(String[] args) {
        System.out.println(new code2918_数组的最小相等和()
                .minSum(new int[]{
                        8,13,15,18,0,18,0,0,5,20,12,27,3,14,22,0}, new int[]{
                        29,1,6,0,10,24,27,17,14,13,2,19,2,11
                }));
    }
    public long minSum(int[] nums1, int[] nums2) {
        long n1 = 0;
        boolean hasZ1 = false;
        long n2 = 0;
        boolean hasZ2 = false;
        for (int i : nums1) {
            if (i == 0) {
                n1++;
                hasZ1 = true;
            } else {
                n1 += i;
            }
        }
        for (int i : nums2) {
            if (i == 0) {
                n2++;
                hasZ2 = true;
            } else {
                n2 += i;
            }
        }
        if(n1>n2){
            return getAns(n2,hasZ2,n1,hasZ1);
        }
        return getAns(n1,hasZ1,n2,hasZ2);

    }
    public long getAns(long n1,boolean z1, long n2, boolean z2){
        if(!z1){
            return n1==n2?n2:-1;
        }
        return n2;
    }



    public boolean threeConsecutiveOdds(int[] arr) {
        if(arr.length<3){
            return false;
        }
        int num =0;
        int index = 0;
        while(index<3){
            if(arr[index]%2!=0){
                num++;
            }
            index++;
        }
        while(index<arr.length){
            if(arr[index]%2!=0){
                num++;
            }
            if(arr[index-2]%2!=0){
                num--;
            }
            if(num==3){
                return true;
            }
            index++;
        }
        return num==3;
    }
}
