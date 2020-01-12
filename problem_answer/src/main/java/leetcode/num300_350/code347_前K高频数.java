package leetcode.num300_350;

import leetcode.util.ShowUtil;

import java.util.*;

public class code347_前K高频数 {

    public static void main(String[] args) {
        List<Integer> ans = new code347_前K高频数().topKFrequent3(
                new int[]{
                        -1, 1, 1, 2, 2, 3
                }, 2
        );
        ShowUtil.showList(ans, true);
    }

    public List<Integer> topKFrequent2(int[] nums, int k) {
        int[] index = new int[nums.length + 1];
        for (int a = 0; a < index.length; a++) {
            index[a] = -1;
        }
        Map<Integer, Integer> map = new HashMap<>();
        for (int a = 0; a < nums.length; a++) {
            int num = map.getOrDefault(nums[a], 0);
            map.put(nums[a], num + 1);
        }
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            index[entry.getValue()] = entry.getKey();
        }
        List<Integer> ans = new ArrayList<>(k);
        for (int a = index.length - 1, num = 0; a >= 0 && num < k; a--) {
            if (index[a] != -1) {
                ans.add(index[a]);
                num++;
            }
        }
        return ans;
    }

    public List<Integer> topKFrequent3(int[] nums, int k) {
        Map<Integer,Integer> map = new HashMap<>();
        for(int num:nums){
            map.put(num,map.getOrDefault(num,0)+1);
        }
        List<Integer>[] list = new List[nums.length+1];
        for(Integer key:map.keySet()){
            if(list[map.get(key)]==null) list[map.get(key)]=new ArrayList<>();
            list[map.get(key)].add(key);
        }
        List<Integer> res = new ArrayList<>();
        for(int i=nums.length;i>=0 && res.size()<k;i--){
            if(list[i]!=null) res.addAll(list[i]);
        }
        return res;
    }
    public List<Integer> topKFrequent(int[] nums, int k) {
        // build hash map : character and how often it appears
        HashMap<Integer, Integer> count = new HashMap();
        for (int n: nums) {
            count.put(n, count.getOrDefault(n, 0) + 1);
        }

        // init heap 'the less frequent element first'
        PriorityQueue<Integer> heap =
                new PriorityQueue<Integer>((n1, n2) -> count.get(n1) - count.get(n2));

        // keep k top frequent elements in the heap
        for (int n: count.keySet()) {
            heap.add(n);
            if (heap.size() > k)
                heap.poll();
        }

        // build output list
        List<Integer> top_k = new LinkedList();
        while (!heap.isEmpty())
            top_k.add(heap.poll());
        Collections.reverse(top_k);
        return top_k;
    }
}
