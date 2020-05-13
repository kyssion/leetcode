package code_test;

import leetcode.util.TreeNode;

import java.util.ArrayList;
import java.util.List;

public class leetcode {

    public static void main(String[] args) {
        System.out.println(new leetcode().jump(new int[]{
                2,1
        }));
    }

    public List<Integer> rightSideView(TreeNode root) {
        List<Integer> item = new ArrayList<>();
        ans(root,item,0);
        return item;
    }

    private void ans(TreeNode root, List<Integer> item, int length) {
        if(root==null){
            return;
        }
        length++;
        if(length>item.size()){
            item.add(root.val);
        }
        ans(root.right,item,length);
        ans(root.left,item,length);
    }


    class NumMatrix {
        int[][] find;
        public NumMatrix(int[][] matrix) {
            if(matrix.length==0){
                find = new int[0][0];
                return;
            }
            find = new int[matrix.length][matrix[0].length];
            for(int a=0;a<matrix.length;a++){
                for(int b=0;b<matrix[a].length;b++){
                    if(a==0){
                        find[a][b] = b==0?matrix[a][b]:find[a][b-1]+matrix[a][b];
                    }else{
                        find[a][b] = b==0?find[a-1][b]+matrix[a][b]:
                                find[a-1][b]+find[a][b-1]+matrix[a][b]-find[a-1][b-1];
                    }
                }
            }
        }

        public int sumRegion(int row1, int col1, int row2, int col2) {
            int delete1 = row1==0?0: find[row1-1][col2];
            int delete2 = col1==0?0 : find[row2][col1-1];
            int add = (row1==0||col1==0)?0:find[row1-1][col1-1];
            return find[row2][col2] - delete1-delete2+add;
        }
    }

    public int jump(int[] nums) {
        int speed = 0;
        int start = 0;
        int end = 0;
        int nextEnd =  nums[start];
        while (start<nums.length&&end < nums.length - 1){
            speed++;
            end =nextEnd;
            int i = start+1;
            while(i<nums.length&&i<=end){
                nextEnd= Math.max(nextEnd,i+nums[i]);
                i++;
            }
            start = i;
        }
        return speed;
    }

}
