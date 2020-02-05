package leetcode.num401_450;

import leetcode.util.TreeNode;

//
public class code449_序列化和反序列化数组 {
    public static void main(String[] args) {
        TreeNode item = new Codec1().deserialize("-1,2,-1,1,-1,3,-1");
        String item2 = new Codec1().serialize(item);
        System.out.println(item2);
    }

    //先序遍历 TODO 数据空间其实可以进行优化的使用字节可以将字符串类型转化成整数类型
    public static class Codec1 {
        // Encodes a tree to a single string.
        public String serialize(TreeNode root){
            StringBuilder ans= new StringBuilder();
            serializeItem(root,ans);
            return ans.substring(1);
        }

        private void serializeItem(TreeNode root, StringBuilder ans) {
            if(root==null){
                ans.append(",").append("-1");
                return;
            }
            ans.append(",").append(root.val);
            serializeItem(root.left,ans);
            serializeItem(root.right,ans);
        }
        int index = 0;
        // Decodes your encoded data to tree.
        public TreeNode deserialize(String data) {
            String[] item = data.split(",");
            index=0;
            return deserializeItem(item);
        }

        private TreeNode deserializeItem(String[] item) {
            if(index>=item.length){
                return null;
            }
            if(item[index].equals("-1")){
                index++;
                return null;
            }
            TreeNode now = new TreeNode(Integer.parseInt(item[index++]));
            now.left = deserializeItem(item);
            now.right = deserializeItem(item);
            return  now;
        }
    }

}
