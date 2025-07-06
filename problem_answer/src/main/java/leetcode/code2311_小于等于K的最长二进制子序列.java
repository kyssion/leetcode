package leetcode;

import java.math.BigInteger;
import java.util.Arrays;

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
        int mod = 1000000007;
        Arrays.sort(nums);  // 先对数组进行排序
        int n = nums.length;
        int[] pow = new int[n];
        pow[0] = 1;
        for(int i = 1; i < n; i++) pow[i] = (pow[i-1] * 2) % mod;
        int left = 0, right = n-1, res = 0;
        while(left <= right){
            if(nums[left] + nums[right] > target) right--;
            else{
                res += pow[right - left];
                res %= mod;
                left++;
            }
        }
        return res;
    }
    public int possibleStringCount(String word) {
        char[] arr = word.toCharArray();
        int ans = 1;
        int a=1,b = 0;
        for(;a<word.length();a++){
            if(arr[a]!=arr[b]){
                ans += a-b-1;
                b=a;
            }
        }
        return ans+a-b-1;
    }
}
