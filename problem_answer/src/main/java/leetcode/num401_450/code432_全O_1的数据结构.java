package leetcode.num401_450;

import java.util.*;

public class code432_全O_1的数据结构 {


    public static void main(String[] args) {
        AllOne allOne = new AllOne();
        allOne.inc("one");
        allOne.inc("one");
        allOne.inc("two");
        allOne.inc("two");
        allOne.inc("two");
        allOne.dec("two");
        allOne.dec("two");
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
            first.names.add("");
            last.names.add("");
        }

        /** Inserts a new key <Key> with value 1. Or increments an existing key by 1. */
        public void inc(String key) {
            if(itemMap.containsKey(key)){
                Integer value = itemMap.get(key);
                Node node = nodeMap.get(value);

                Node newNode = nodeMap.get(value+1);
                node.names.remove(key);
                if(node.names.isEmpty()){
                    node.left.right = node.right;
                    node = node.left;
                }
                if(newNode==null){
                    newNode = new Node();
                    newNode.left =node;
                    newNode.right = node.right;
                    node.right = newNode;
                    newNode.right.left = newNode;
                    newNode.num=value+1;
                }
                newNode.names.add(key);
                nodeMap.put(value+1,newNode);
                nodeMap.put(value,node);
            }else{
                Node newNode = nodeMap.get(1);
                if(newNode==null){
                    newNode = new Node();
                    newNode.left =first;
                    newNode.right = first.right;
                    first.right = newNode;
                    newNode.right.left = newNode;
                    newNode.num=1;
                }
                newNode.names.add(key);
                nodeMap.put(1,newNode);
                itemMap.put(key,1);
            }
        }

        /** Decrements an existing key by 1. If Key's value is 1, remove it from the data structure. */
        public void dec(String key) {
            if(!itemMap.containsKey(key)){
                return;
            }

            Integer value = itemMap.get(key);
            Node nowNode = nodeMap.get(value);
            nowNode.names.remove(key);
            if(nowNode.names.isEmpty()){
                nowNode.left.right = nowNode.right;
                nowNode = nowNode.left;
            }
            if(value==1){
                itemMap.remove(key);
            }else{
                Node newNode = nodeMap.get(value-1);
                if(newNode==null){
                    newNode = new Node();
                    nowNode.num = value-1;
                    newNode.left = nowNode.left;
                    newNode.right = nowNode;
                    nowNode.left = newNode;
                }
                nowNode.names.add(key);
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
