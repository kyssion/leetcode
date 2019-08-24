package kyssion.leetcode.num401_450;

import kyssion.leetcode.util.TreeNode;

import java.util.HashMap;

public class code437_路径总和3_P {
    public static void main(String[] args) {
        System.out.println(new code437_路径总和3_P().pathSum2(
                TreeNode.create(new int[]{
                        10,5,-3,3,2,-1,11,3,-2,-1,1
                }),3
        ));
    }

    int num = 0;

    public int pathSum(TreeNode root, int sum){
        if(root==null){
            return num;
        }
        getPathSumRoot(root,sum);
        pathSum(root.left,sum);
        pathSum(root.right,sum);
        return num;
    }

    public void getPathSumRoot(TreeNode root,int sum) {
        if(root==null){
            return;
        }
        if(root.val==sum){
            num++;
        }
        getPathSumRoot(root.left,sum-root.val);
        getPathSumRoot(root.right,sum-root.val);
    }

    /**
     * 单递归map优化  核心思想就是将这个map 变成图的思想,通过这种方法可以使用一个map来标记路径
     * @param root
     * @param sum
     * @return
     */
    public int pathSum2(TreeNode root, int sum) {
        HashMap<Integer, Integer> map = new HashMap<Integer, Integer>();
        map.put(0, 1);
        return helper(root, map, sum, 0);
    }

    int helper(TreeNode root, HashMap<Integer, Integer> map, int sum, int pathSum){
        int res = 0;
        if(root == null) return 0;

        pathSum += root.val;
        res += map.getOrDefault(pathSum - sum, 0);
        map.put(pathSum, map.getOrDefault(pathSum, 0) + 1);
        res = helper(root.left, map, sum, pathSum) + helper(root.right, map, sum, pathSum) + res;
        map.put(pathSum, map.get(pathSum) - 1);
        return res;
    }
}
