package leetcode.num251_300;

import leetcode.util.TreeNode;

import java.util.Arrays;
import java.util.LinkedList;

public class code297_二叉树序列化反序列化 {
    public class Codec {

        public String serialize(TreeNode root) {
            return recursiveSerialize(root, new StringBuilder()).toString();
        }

        public StringBuilder recursiveSerialize(TreeNode root, StringBuilder res) {
            if (root == null) {
                res.append("null,");
                return res;
            }
            res.append(root.val).append(",");
            recursiveSerialize(root.left, res);
            recursiveSerialize(root.right, res);
            return res;
        }

        public TreeNode deserialize(String data) {
            return recursiveDeserialize(new LinkedList<>(Arrays.asList(data.split(","))));
        }

        public TreeNode recursiveDeserialize(LinkedList<String> data) {
            String first = data.removeFirst();
            if (first.equals("null")) return null;
            TreeNode node = new TreeNode(Integer.parseInt(first));
            node.left = recursiveDeserialize(data);
            node.right = recursiveDeserialize(data);
            return node;
        }
    }

}
