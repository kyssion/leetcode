package leetcode.num401_450;

import leetcode.util.TreeNode;

import java.util.HashSet;
import java.util.Set;

public class code437_路径综合3 {
//    有错误
    int ans=0;
    public int pathSum(TreeNode root, int sum) {
        Set<Integer> set = new HashSet<>();
        ans = 0;
        find(root,set,sum,0);
        return ans;
    }

    private void find(TreeNode root, Set<Integer> set, int sum,int beforeAll) {
        if(root==null){
            return;
        }
        int now = root.val+ beforeAll;
        int need = now-sum;
        if(need==0){
            ans++;
        }
        if(set.contains(need)) {
            ans++;
        }
        set.add(now);
        find(root.left,set,sum,now);
        find(root.right,set,sum,now);
        set.remove(now);
    }
}
