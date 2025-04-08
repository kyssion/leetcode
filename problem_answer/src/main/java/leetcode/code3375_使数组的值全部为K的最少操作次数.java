package leetcode;

public class code3375_使数组的值全部为K的最少操作次数 {
    public static void main(String[] args) {
        System.out.println(new code3375_使数组的值全部为K的最少操作次数().minOperations(new int[]{5,2,5,4,5},2));
    }
    public int minOperations(int[] nums, int k) {
        boolean[] item = new boolean[101];
        for (int num : nums) {
            item[num] = true;
        }
        int ans = 0;
        for (int i = 0; i < item.length; i++) {
            if(!item[i]){
                continue;
            }
            if(i<k){
                return -1;
            }
            if(i!=k){
                ans++;
            }
        }
        return ans;
    }
}
