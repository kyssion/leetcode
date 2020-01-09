package leetcode.num251_300;

import java.util.ArrayList;
import java.util.List;

public class code282_给表达式添加运算符号 {
    public List<String> addOperators(String num, int target) {
        char[] index = num.toCharArray();
        return ans(index, 0, target);
    }

    private List<String> ans(char[] index, int i, int target) {
        if (i >= index.length) {
            return new ArrayList<>();
        }
        List<String> itemList = new ArrayList<>();
        int now = 0;
        List<String> next = new ArrayList<>();
        while (i < index.length) {
            now = now * 10 + index[i] - '0';
            if (index[1] != '0') {
                next = ans(index, i + 1, target - now);
                if (next.size() > 0) {
                    for (String itemEnd : next) {
                        itemList.add(now + "+" + itemEnd);
                    }
                }
            }
            i++;
        }
        return itemList;
    }

    private void update(List<String> item, int num, List<String> ans) {
        if(item.size()!=0){

        }
    }
}
