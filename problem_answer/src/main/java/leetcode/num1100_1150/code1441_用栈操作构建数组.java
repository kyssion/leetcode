package leetcode.num1100_1150;

import java.util.ArrayList;
import java.util.List;

public class code1441_用栈操作构建数组 {

    public static void main(String[] args) {
        System.out.println(new code1441_用栈操作构建数组()
        .buildArray(new int[]{
                2,6,7,8,9
        },9));
    }

    public List<String> buildArray(int[] target, int n){
        int now = 1;
        List<String> ans = new ArrayList<>();
        for(int a=0;a<target.length;a++){
            while(now!=target[a]){
                ans.add("Push");
                ans.add("Pop");
                now++;
            }
            ans.add("Push");
            now++;
        }
        return ans;
    }
}
