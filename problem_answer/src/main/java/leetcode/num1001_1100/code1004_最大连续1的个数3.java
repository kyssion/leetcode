package leetcode.num1001_1100;

public class code1004_最大连续1的个数3 {
    public int longestOnes(int[] arr, int k) {
        if (arr.length==0){
            return 0;
        }
        int now = 0;
        int max = 0;
        int start = 0;
        int end = 0;
        while(end<arr.length){
            if(arr[end]==1){
                end++;
                now++;
                continue;
            }
            if(k>0){
                k--;
            }else{
                while(start<end){
                    now--;
                    if(arr[start]==2){
                        start++;
                        break;
                    }
                    start++;
                }
            }
            arr[end]=2;
            now++;
            max = Math.max(now,max);
        }
        return max;
    }
}
