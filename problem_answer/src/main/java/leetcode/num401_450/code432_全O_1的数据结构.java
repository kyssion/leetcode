package leetcode.num401_450;

import java.util.*;


/**
 * 其实这道题最快的是使用基本遍历的方法来做 , 玄学,  本质上就是一个双向链表+ hashmap
 */
public class code432_全O_1的数据结构 {

    public static void main(String[] args) {
        AllOne allOne = new AllOne();
        allOne.inc("a");
        allOne.dec("a");
        allOne.inc("a");
        allOne.dec("a");
        System.out.println(allOne.getMaxKey());
        System.out.println(allOne.getMinKey());
    }

    static class AllOne {
        Map<String,Integer> itemMap = new HashMap<>();
        Map<Integer,Node> nodeMap= new HashMap<>();
        class Node {
            Set<String> names=new HashSet<>();
            int num;
            Node left;
            Node right;
        }
        Node first = new Node();
        Node last = new Node();
        /** Initialize your data structure here. */
        public AllOne() {
            first.right = last;
            last.left = first;
        }

        /** Inserts a new key <Key> with value 1. Or increments an existing key by 1. */
        public void inc(String key) {
            Integer value = itemMap.getOrDefault(key,0);
            Node nowNode = nodeMap.get(value);
            Node needNode = nodeMap.get(value+1);
            if(nowNode==null){
                nowNode=first;
            }else{
                nowNode.names.remove(key);
                if (nowNode.names.isEmpty()){
                    Node right = nowNode.right;
                    Node left = nowNode.left;
                    left.right = right;
                    right.left = left;
                    nowNode.left = null;
                    nowNode.right=null;
                    nowNode= left;
                    nodeMap.remove(value);
                }
            }

            if(needNode==null){
                needNode= new Node();
                needNode.num= value+1;
                needNode.left = nowNode;
                needNode.right = nowNode.right;
                nowNode.right.left = needNode;
                nowNode.right = needNode;
            }

            needNode.names.add(key);
            nodeMap.put(value+1,needNode);
            itemMap.put(key,value+1);

        }

        /** Decrements an existing key by 1. If Key's value is 1, remove it from the data structure. */
        public void dec(String key) {
            Integer value = itemMap.getOrDefault(key,0);
            Node nowNode = nodeMap.get(value);
            Node needNode = nodeMap.get(value-1);
            if(nowNode==null){
                return;
            }
            nowNode.names.remove(key);
            if(nowNode.names.isEmpty()){
                Node right = nowNode.right;
                Node left = nowNode.left;
                left.right = right;
                right.left = left;
                nowNode.left = null;
                nowNode.right=null;
                nowNode= right;
                nodeMap.remove(value);
            }
            if(value!=1) {
                if (needNode == null) {
                    needNode = new Node();
                    needNode.num = value - 1;
                    needNode.left = nowNode.left;
                    needNode.right = nowNode;
                    nowNode.left.right = needNode;
                    nowNode.left = needNode;
                }

                needNode.names.add(key);
                nodeMap.put(value - 1, needNode);
                itemMap.put(key, value - 1);
            }else{
                itemMap.remove(key);
            }
        }

        /** Returns one of the keys with maximal value. */
        public String getMaxKey() {
            return last.left == first?"":last.left.names.iterator().next();
        }

        /** Returns one of the keys with Minimal value. */
        public String getMinKey() {
            return first.right==last?"":first.right.names.iterator().next();
        }
    }
}
