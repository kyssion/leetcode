package kyssion.leetcode.num201_250;


import java.util.ArrayList;
import java.util.List;

public class code241_为运算表达式设计优先级 {

    public static void main(String[] args) {
        List<Integer> ans = new code241_为运算表达式设计优先级().diffWaysToCompute(
                "2*3-4*5"
        );
        System.out.println();
    }

    public List<Integer> diffWaysToCompute(String input) {
        if ("".equals(input)) {
            return new ArrayList<>();
        }
        return ans(input.toCharArray(), 0, input.length() - 1);
    }

    private List<Integer> ans(char[] arr, int start, int end) {
        List<Integer> ans = new ArrayList<>();
        if (start > end) {
            return ans;
        }
        int left = start;
        boolean isNum = true;
        while (start < end) {
            if (!(arr[start] >= '0' && arr[start] <= '9')) {
                isNum = false;
                ans.addAll(chartList(
                        ans(arr, left, start - 1), ans(arr, start + 1, end), arr[start]
                ));
            }
            start++;
        }
        if (isNum) {
            ans.add(Integer.parseInt(
                    new String(arr, left, end - left + 1)
            ));
        }
        return ans;
    }

    public List<Integer> chartList(List<Integer> one, List<Integer> two, char ddd) {
        List<Integer> ans = new ArrayList<>();
        for (Integer i : one) {
            for (Integer j : two) {
                if (ddd == '+') {
                    ans.add(i + j);
                } else if (ddd == '-') {
                    ans.add(i - j);
                } else if (ddd == '*') {
                    ans.add(i * j);
                } else if (ddd == '/') {
                    ans.add(i / j);
                } else {
                    return null;
                }
            }
        }
        return ans;
    }
}