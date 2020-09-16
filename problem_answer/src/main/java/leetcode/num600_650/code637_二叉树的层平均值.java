package leetcode.num600_650;

import leetcode.util.TreeNode;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class code637_二叉树的层平均值 {

    public List<Double> averageOfLevels(TreeNode root) {
        if(root==null){
            return new ArrayList<>();
        }
        List<Double> ans = new ArrayList<>();
        List<TreeNode> itemList = new ArrayList<>();
        itemList.add(root);
        int  start = 0;
        int end = 1;
        while(start<end){
            int all = 0;
            double nums = 0;
            while(start<end){
                all++;
                TreeNode next = itemList.get(start);
                if(next.left!=null){
                    itemList.add(next.left);
                }
                if(next.right!=null){
                    itemList.add(next.right);
                }
                nums+= next.val;
                start++;
            }
            if(all!=0){
                ans.add(nums/all);
            }
            start = end;
            end = itemList.size();
        }
        return ans;
    }
}
