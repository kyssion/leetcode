package data.code2025_10_28;

public class code3354_使数组元素等于零 {
    public static void main(String[] args) {
        System.out.println(new code3354_使数组元素等于零().countValidSelections(
                new int[]{1,0,2,0,3}
        ));
    }
    public int countValidSelections(int[] nums) {
        if(nums.length==0){
            return 0;
        }
        int[] beforeAll = new int[nums.length];
        beforeAll[0] = nums[0];
        for(int i=1;i<nums.length;i++){
            beforeAll[i] = beforeAll[i-1]+nums[i];
        }
        int all = beforeAll[nums.length-1];
        int ans = 0;
        for(int i = 0;i<nums.length;i++){
            if(nums[i]==0 ){
                int left = i ==0 ? 0 : beforeAll[i-1];
                int right = i==nums.length-1 ? 0 :all - beforeAll[i];
                if(left==right){
                    ans += 2;
                }
            }
        }
        return ans;
    }
}
