package data.code2026;

import leetcode.util.TreeNode;

public class code1161_最大层内元素和 {
    public int maxLevelSum(TreeNode root) {
        int index = 0;
        int maxNum = 0;
        TreeNode[] nodeArr = new TreeNode[20000];
        int startIndex = 0;
        int endIndex = 0;
        nodeArr[endIndex++] = root;
        int indexNow = 1;
        // 0 1
        while(startIndex<endIndex){
            int nextEndIndex = endIndex;
            int numNow = 0;
            while(startIndex<endIndex){
                TreeNode item = nodeArr[startIndex];
                numNow = numNow+item.val;
                if(item.left!=null){
                    nodeArr[nextEndIndex++] = item.left;
                }
                if(item.right!=null){
                    nodeArr[nextEndIndex++] = item.right;
                }
                startIndex++;
            }
            startIndex = endIndex;
            endIndex = nextEndIndex;
            if(numNow>maxNum){
                maxNum = numNow;
                index = indexNow;
            }
            indexNow++;
        }
        return  index;
    }
}
