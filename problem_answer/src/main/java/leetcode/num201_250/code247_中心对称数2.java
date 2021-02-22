package leetcode.num201_250;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class code247_中心对称数2 {

    public static void main(String[] args) {
        System.out.println(
                new code247_中心对称数2().findStrobogrammatic2(4)
        );
    }

    char[] canAdd = new char[]{
            '0','1','8'
    };
    public List<String> findStrobogrammatic2(int n) {
        boolean hasCenter = n%2==0;
        char[] item = new char[n];
        List<String> ans = new ArrayList<>();
        if(hasCenter){
            int center = n/2;
            create(center-1,ans,item);
        }else{
            if(n==1){
                ans.add("0");
                ans.add("1");
                ans.add("8");
            }else{
                int center = n/2;
                for(char i : canAdd) {
                    item[center] = i;
                    create(center - 1, ans, item);
                }
            }
        }
        ans.sort(String::compareTo);
        return ans;
    }
    public void create(int index,List<String> ans,char[] item){
        if(index==0){
            for(int a=1;a<canAdd.length;a++){
                item[0]= canAdd[a];
                item[item.length-1] = canAdd[a];
                ans.add(new String(item));
            }
            item[0] = '6';
            item[item.length-1] = '9';
            ans.add(new String(item));
            item[0] = '9';
            item[item.length-1] = '6';
            ans.add(new String(item));
            return;
        }
        for (char i : canAdd){
            item[index] = i;
            item[item.length-1-index] = i;
            create(index-1,ans,item);
        }
        item[index] = '6';
        item[item.length-1-index] = '9';
        create(index-1,ans,item);
        item[index] = '6';
        item[item.length-1-index] = '9';
        create(index-1,ans,item);
    }
}
