package leetcode;

public class code2179_统计数组中好三元数目 {
    public static void main(String[] args) {
        System.out.println(new code2179_统计数组中好三元数目().goodTriplets(new int[]{4,0,1,3,2}, new int[]{4,1,0,2,3}));
    }
    // 0 1 2 3 4 5 6 7 8 9

    class TreeNode{
        int val;
        long Num;
        TreeNode left;
        TreeNode right;
        public TreeNode(int val) {
            this.val = val;
       }
    }

    public long goodTriplets(int[] nums1, int[] nums2) {
        int maxNum = nums1.length-1;
        TreeNode map = getMap(0 , nums1.length-1);
        long ans = 0;

        // nums2 中每一个值在的位置
        int[] indexMap = new int[nums2.length];
        for (int a=0;a<nums2.length;a++){
            indexMap[nums2[a]] = a;
        }
        for(int a=0;a<nums1.length;a++){
            int nums2Index = indexMap[nums1[a]];
            rebuildTree(map,nums2Index);
            long findNum = queryRight(map,nums2Index);
            ans = ans + (a-findNum+1)*(nums2.length-nums2Index-findNum);
        }
        return ans;
    }

    private long queryRight(TreeNode map, int nums2Index) {
        if(map.val == nums2Index){
            return map.Num;
        }
        if(map.val<nums2Index){
            return queryRight(map.right,nums2Index);
        }
        return map.Num + queryRight(map.left,nums2Index);
    }

    private void rebuildTree(TreeNode map, int nums2Index) {
        if(map==null){
            return;
        }
        if(map.val == nums2Index){
            map.Num++;
            return;
        }
        if(nums2Index <map.val){
            rebuildTree(map.left,nums2Index);
            return;
        }
        rebuildTree(map.right,nums2Index);
        map.Num++;
    }

    private TreeNode getMap(int i, int length) {
        if(i == length){
            return new TreeNode(i);
        }
        if(i == length-1){
            TreeNode ansI = new TreeNode(i);
            TreeNode ansJ = new TreeNode(length);
            ansJ.left = ansI;
            return ansJ;
        }
        TreeNode ans = new TreeNode(i+(length-i)/2);
        TreeNode left = getMap(i,ans.val-1);
        TreeNode right = getMap(ans.val+1,length);
        ans.left = left;
        ans.right = right;
        return ans;
    }
}
