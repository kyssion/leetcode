package leetcode.num551_600;

public class code566_重塑矩阵 {
    public int[][] matrixReshape(int[][] nums, int r, int c) {
        if(nums.length==0||nums.length*nums[0].length!=r*c){
            return nums;
        }
        int length = 0;
        int[][] newItem = new int[r][c];
        for(int a=0;a<nums.length;a++){
            for(int b = 0;b<nums[a].length;b++){
                int newR = length/c;
                int newC = length%c;
                newItem[newR][newC] = nums[a][b];
                length++;
            }
        }
        return newItem;
    }
}
