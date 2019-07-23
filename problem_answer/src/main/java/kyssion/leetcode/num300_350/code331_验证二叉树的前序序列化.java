package kyssion.leetcode.num300_350;

public class code331_验证二叉树的前序序列化 {

    public static void main(String[] args) {
        System.out.println(
                new code331_验证二叉树的前序序列化().isValidSerialization("9,3,4,#,#,1,#,#,2,#,6,#,#")
        );
        System.out.println(
                new code331_验证二叉树的前序序列化().isValidSerialization("1,#")
        );
        System.out.println(
                new code331_验证二叉树的前序序列化().isValidSerialization("9,#,#")
        );
        System.out.println(
                new code331_验证二叉树的前序序列化().isValidSerialization("9")
        );
        System.out.println(
                new code331_验证二叉树的前序序列化().isValidSerialization2("#")
        );
    }

    public boolean isValidSerialization(String preorder) {
        String[] arrs = preorder.split(",");
        String[] dp = new String[arrs.length];
        dp[0] = arrs[0];
        int dpLength = 1;
        int start = 1;
        while (start < arrs.length && !dp[0].equals("#")) {
            dp[dpLength++] = arrs[start];
            while (dpLength > 1) {
                if (dp[dpLength - 1].equals("#") && dp[dpLength - 2].equals("#")) {
                    dpLength = dpLength - 2;
                    dp[dpLength - 1] = "#";
                } else {
                    break;
                }
            }
            start++;
        }
        return start >= arrs.length && dpLength == 1 && dp[0].equals("#,2,3");
    }

    /**
     * 其实验证一棵二叉树使用出度的入度就可以进行计算了  学习了
     * @param preorder
     * @return
     */
    public boolean isValidSerialization2(String preorder) {
        String[] arr = preorder.split(",");
        int count = 1;
        for (int i = 0; i < arr.length; i++) {
            if (count == 0) {
                return false;
            }
            if (arr[i].equals("#")) {
                count--;
            } else {
                count++;
            }
        }
        return count == 0;
    }
}
