package leetcode;

import java.util.*;

/**
 * 给定一个数组 candidates 和一个目标数 target ，找出 candidates 中所有可以使数字和为 target 的组合。
 *
 * candidates 中的每个数字在每个组合中只能使用一次。
 *
 * 说明：
 *
 * 所有数字（包括目标数）都是正整数。
 * 解集不能包含重复的组合。
 * 示例 1:
 *
 * 输入: candidates = [10,1,2,7,6,1,5], target = 8,
 * 所求解集为:
 * [
 *   [1, 7],
 *   [1, 2, 5],
 *   [2, 6],
 *   [1, 1, 6]
 * ]
 * 示例 2:
 *
 * 输入: candidates = [2,5,2,1,2], target = 5,
 * 所求解集为:
 * [
 *   [1,2,2],
 *   [5]
 * ]
 */
public class Code39 {
    public static void main(String[] args) {
        List<List<Integer>> list = new Code39().combinationSum2(new int[]{2, 2, 2}, 2);
        for (List<Integer> list1 : list) {
            for (Integer integer : list1) {
                System.out.print(integer + " ");
            }
            System.out.println();
        }
    }

    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> arrayList = new ArrayList<>();
        Arrays.sort(candidates);
        run(0, target, candidates, arrayList, new LinkedList<>(), new HashSet<String>());
        return arrayList;
    }

    public void run(int start, int target, int[] candates, List<List<Integer>> lists, LinkedList<Integer> item, HashSet<String> set) {
        if (target == 0) {
            lists.add(new LinkedList<>(item));
            return;
        }
        if (target < 0) {
            return;
        }
        for (int a = start; a < candates.length; a++) {
            if(candates[a]>target||(a>start&&candates[a-1]==candates[a])){
                continue;
            }
            item.addLast(candates[a]);
            run(a + 1, target - candates[a], candates, lists, item, set);
            item.removeLast();
        }
    }
}
