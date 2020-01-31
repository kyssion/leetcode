package leetcode.num101_150;

import leetcode.util.Node;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class code133_克隆图 {
    /*
// Definition for a Node.
class Node {
    public int val;
    public List<Node> neighbors;

    public Node() {}

    public Node(int _val,List<Node> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
};
*/
    public Node cloneGraph(Node node) {
        if (node == null) {
            return null;
        }

        //前一个结点为原结点，后一个节点为复制后的结点
        HashMap<Node, Node> hashMap = new HashMap<>();
        return dfs(node, hashMap);
    }

    private Node dfs(Node node, HashMap<Node, Node> hashMap) {
        if (hashMap.containsKey(node)) {
            return hashMap.get(node);
        }

        Node cloneNode = new Node();
        hashMap.put(node, cloneNode);

        cloneNode.val = node.val;

//        List<Node> list = new ArrayList<>();
//        for (Node temp : node.neighbors) {
//            list.add(dfs(temp, hashMap));
//        }
//
//        cloneNode.neighbors = list;
//
        return cloneNode;
    }
}
