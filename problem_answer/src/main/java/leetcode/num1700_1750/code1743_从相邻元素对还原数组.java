package leetcode.num1700_1750;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class code1743_从相邻元素对还原数组 {
    public int[] restoreArray(int[][] adjacentPairs) {
        Map<Integer, List<Integer>> map = new HashMap<Integer, List<Integer>>();
        for (int[] adjacentPair : adjacentPairs) {
            map.putIfAbsent(adjacentPair[0], new ArrayList<Integer>());
            map.putIfAbsent(adjacentPair[1], new ArrayList<Integer>());
            map.get(adjacentPair[0]).add(adjacentPair[1]);
            map.get(adjacentPair[1]).add(adjacentPair[0]);
        }

        int n = adjacentPairs.length + 1;
        int[] ret = new int[n];
        for (Map.Entry<Integer, List<Integer>> entry : map.entrySet()) {
            int e = entry.getKey();
            List<Integer> adj = entry.getValue();
            if (adj.size() == 1) {
                ret[0] = e;
                break;
            }
        }

        ret[1] = map.get(ret[0]).get(0);
        for (int i = 2; i < n; i++) {
            List<Integer> adj = map.get(ret[i - 1]);
            ret[i] = ret[i - 2] == adj.get(0) ? adj.get(1) : adj.get(0);
        }
        return ret;
    }
}


class Node{
    public int value;
    public Node n1 = null;
    public Node n2 = null;
    public Node(int value){
        this.value = value;
    }
}

class Solution {
    public int[] restoreArray(int[][] adjacentPairs) {
        int[] ret = new int[adjacentPairs.length + 1];
        Map<Integer,Node> map = new HashMap<>();
        for(int[] pair:adjacentPairs){
            Node a = map.get(pair[0]);
            if(a == null){
                a = new Node(pair[0]);
                map.put(pair[0],a);
            }
            Node b = map.get(pair[1]);
            if(b == null){
                b = new Node(pair[1]);
                map.put(pair[1],b);
            }
            if(a.n1==null)
                a.n1 = b;
            else a.n2 = b;
            if(b.n1==null)
                b.n1 = a;
            else b.n2 = a;
        }
        Node p = null;
        for(Node n:map.values()){
            if(n.n2 == null){
                p = n;
                break;
            }
        }
        ret[0] = p.value;
        Node pre = p;
        p = p.n1;
        for(int i=1;i<ret.length;i++){
            ret[i] = p.value;
            if(p.n1==pre){
                pre = p;
                p = p.n2;
            }
            else{
                pre = p;
                p = p.n1;
            }
        }
        return ret;
    }
}