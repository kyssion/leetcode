package leetcode.code3396;

public class _使数组元素互不相同所需的最少操作次数 {
    public static void main(String[] args) {
        System.out.println(new _使数组元素互不相同所需的最少操作次数().minimumOperations(new int[]{
                4,5,6,4,4
        }));
    }
    public int minimumOperations(int[] nums) {
        int[] map = new int[101];
        int speed = 0;
        for (int num : nums) {
            if (map[num] == 1) {
                speed++;
            }
            map[num]++;
        }
        int index = 0;
        while (index < nums.length&&speed>0) {
            int item = map[nums[index++]];
            if(item ==0){
                continue;
            }
            item--;
            map[nums[index-1]] = item;
            if (item == 1) {
                speed--;
            }
        }
        return (int) Math.ceil((double)index/3);
    }
}
