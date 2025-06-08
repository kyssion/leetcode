package leetcode;

import leetcode.util.ShowUtil;

import java.util.ArrayList;
import java.util.List;

public class code386_字典序排数 {
    public static void main(String[] args) {
        List<Integer> ans = new code386_字典序排数().lexicalOrder(100);
        ShowUtil.showList(ans,false);
    }
    public List<Integer> lexicalOrder(int n) {
        List<Integer> res = new ArrayList<>();
        int max = Math.min(9,n);
        for(int i=1;i<=max;i++){
            getAns(i,res,n);
        }
        return res;
    }

    private void getAns(int i, List<Integer> res,int n) {
        if(i>n) return;
        res.add(i);
        for(int a=0;a<=9;a++){
            getAns(i*10+a,res,n);
        }
    }

}
