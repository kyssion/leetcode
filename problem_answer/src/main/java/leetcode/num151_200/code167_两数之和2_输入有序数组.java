package leetcode.num151_200;

import com.sun.xml.internal.bind.v2.model.util.ArrayInfoUtil;
import leetcode.util.ShowUtil;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class code167_两数之和2_输入有序数组 {

    public static void main(String[] args) throws Exception {
        int[] a=new code167_两数之和2_输入有序数组().twoSum(new int[]{
                2,7,11,15
        },9);
        ShowUtil.showArr(a);
    }

    public int[] twoSum(int[] numbers, int target) {
        Map<Integer,Integer> ans = new HashMap<>();
        int[] ant = new int[2];
        for (int a = 0 ;a<numbers.length ; a++) {
            int end = target - numbers[a];
            if(ans.containsKey(end)){
                ant[0] = ans.get(end);
                ant[1] = a+1;
                break;
            }
            ans.put(numbers[a],a+1);
        }
        return ant;
    }

    /**
     * 这里有个条件就是有序数组,利用有序数组就能快速的解决这个问题
     * @param numbers
     * @param target
     * @return
     */
    public int[] twoSum2(int[] numbers, int target) {
        int l = 0, r = numbers.length - 1;
        if ((numbers[0] + numbers[1]) > target || (numbers[numbers.length - 2] + numbers[numbers.length - 1]) < target)
            return null;
        while (l < r) {
            if ((numbers[l] + numbers[r]) == target)
                return new int[]{l + 1, r + 1};
            else if ((numbers[l] + numbers[r]) > target)
                r--;
            else
                l++;
        }
        return null;
    }

}
