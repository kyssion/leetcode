package leetcode.num1001_1100;

import leetcode.util.TreeNode;
import sun.reflect.generics.tree.Tree;

import java.util.LinkedList;
import java.util.Queue;

public class code1028_从先序遍历还原二叉树 {
    public TreeNode recoverFromPreorder(String s) {

        char[] data = s.toCharArray();

        TreeNode root = new TreeNode(data[0]-'a');
        Queue<TreeNode> treeNodes = new LinkedList<>();
        treeNodes.add(root);

        int legnth = 1;
        ans(treeNodes,data,legnth);
        return root;
    }

    /**
     * 递归方法
     * @param treeNodes
     * @param data
     * @param legnth
     */
    private void ans(Queue<TreeNode> treeNodes, char[] data, int legnth) {
        int needSpeed = getSpeed(data,legnth);
        int nowSpeed = treeNodes.size();
        TreeNode parent = treeNodes.peek();
        if(parent==null){
            return;
        }
        if(needSpeed==nowSpeed){

        }
    }

    private int getSpeed(char[] data, int legnth) {
        int speed = 0;
        int index = legnth;
        while(index<data.length&&data[index]!='-'){
            speed++;
            index++;
        }
        return speed;
    }
}
