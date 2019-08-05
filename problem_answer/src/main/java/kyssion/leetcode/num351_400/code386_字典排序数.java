package kyssion.leetcode.num351_400;


import java.util.ArrayList;
import java.util.List;

public class code386_字典排序数 {
    public static void main(String[] args) {
        List<Integer> list =  new code386_字典排序数().lexicalOrder(13);
    }
    public List<Integer> lexicalOrder(int n) {
        List<Integer> arr = new ArrayList<>();
        if (n <= 0) {
            return arr;
        }
        for (int a = 1; a <= 9; a++) {
            if(a>n){
                break;
            }
            arr.add(a);
            ans(a, n, arr);
        }
        return arr;
    }

    public void ans(int item, int top, List<Integer> arr) {
        if (item > top) {
            return;
        }
        for (int a = 0; a <= 9; a++) {
            int now = item * 10 + a;
            if(now>top){
                return;
            }
            arr.add(now);
            ans(now, top,arr);
        }
    }
}
