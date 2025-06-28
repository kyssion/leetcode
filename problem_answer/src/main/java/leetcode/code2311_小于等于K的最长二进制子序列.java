package leetcode;

import java.math.BigInteger;

public class code2311_小于等于K的最长二进制子序列 {
    public static void main(String[] args) {
        System.out.println(new code2311_小于等于K的最长二进制子序列().longestSubsequence("10010101010010101001010101010001001001000101010010101010100010100100101010101001010101010100010101010101010101010101001001001001000101010110101001000100100000100101000010000000100100010010000100101010010101001001010010000001001001",5  ));
    }
    public int longestSubsequence(String s, int k) {
        char[] arr = s.toCharArray();
        int ans = 0;
        for(int i = 0; i < arr.length; i++){
            ans = Math.max(ans,checkLength(arr,i,k));
        }
        return ans;
    }

    private int checkLength(char[] arr, int i, int k) {
        BigInteger num =BigInteger.valueOf(0);
        BigInteger bigKey = BigInteger.valueOf(0);
        BigInteger bigIndex = BigInteger.valueOf(1);
        int length = 0;
        while(i>=0){
            if(arr[i]=='1'&&num.add(bigIndex).compareTo(bigKey)<=0||arr[i]=='0'){
                length++;
                num = num.add(bigIndex.multiply(BigInteger.valueOf(arr[i]-'0')));
                bigIndex = bigIndex.multiply(BigInteger.valueOf(2));
            }
        }
        System.out.println(num +"---"+ length);
        return length;
    }
    public int numSubseq(int[] nums, int target) {
        int[] modMap = new int[10001];
        int mod = 1000000007;
        modMap[1] = 1;
        for(int i=2; i<nums.length; i++){
            modMap[i] = (modMap[i-1]*i)%mod+i;
        }
    }
}
