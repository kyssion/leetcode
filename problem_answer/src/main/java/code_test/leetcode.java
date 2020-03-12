package code_test;

import leetcode.util.ListNode;

import java.util.*;

public class leetcode {

    List<Integer> list = new ArrayList<>();

    public static void main(String[] args) {

    }
    class TestThread extends Thread{

        List<Integer> list;

        public TestThread(List<Integer> lits){
            this.list = list;
        }

        @Override
        public void run() {
            int a = 0;
            while(true){
                list.add(a);
            }
        }
    }

    public static void main2(String[] args) {
        System.out.println(new leetcode().generateParenthesis(6));
    }

    public List<String> generateParenthesis(int n) {
        List<String> ans = new ArrayList<>();
        char[] item = new char[n*2];
        getAns2(n,n,ans,item,0);
        return ans;
    }

    //1
    private void getAns(int left, int right,int all, List<String> ans,char[] item, int length) {
        if(left==right&&left==all){
            ans.add(new String(item));
            return;
        }
        if(left<all){
            item[length] = '(';
            getAns(left+1,right,all,ans,item,length+1);
        }
        if(left>right){
            item[length] = ')';
            getAns(left,right+1,all,ans,item,length+1);
        }
    }

    private void getAns2(int left ,int right , List<String> ans,char[] item,int length){
        if(left==right&&right==0){
            ans.add(new String(item));
            return;
        }
        //用了 余额有意思
        if(left>right){
            return;
        }
        if(left>0){
            item[length]= '(';
            getAns2(left-1,right,ans,item,length+1);
        }
        if(right>0){
            item[length] = ')';
            getAns2(left,right-1,ans,item,length+1);
        }

    }

    public String longestCommonPrefix(String[] strs) {
        if(strs==null||strs.length==0){
            return "";
        }
        if(strs.length==1){
            return strs[0];
        }
        int index = Integer.MAX_VALUE;
        for (int a=0;a<strs.length;a++){
            if(strs[a].length()<index){
                index = strs[a].length();
            }
        }
        StringBuilder st = new StringBuilder();
        for (int a = 0;a<index;a++){
            boolean isSame = true;
            for (int b=1;b<strs.length;b++){
                if(strs[b].charAt(a)!=strs[0].charAt(a)){
                    isSame = false;
                    break;
                }
            }
            if(isSame){
                st.append(strs[0].charAt(a));
            }else{
                break;
            }
        }
        return st.toString();
    }
    public int maxProfit(int[] prices) {
        if(prices.length<=1){
            return 0;
        }
        int minBefore = prices[0];
        int max = 0;
        for (int a=1;a<prices.length;a++){
            if(prices[a]>=minBefore){
                max = Math.max(max,prices[a]-minBefore);
            }else{
                minBefore= prices[a];
            }
        }
        return max;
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
