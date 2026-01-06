package data.code2025_11_29;

import java.util.*;

public class code3512_使数组和能被K整除的最少操作次数 {
    public int minOperations(int[] nums, int k) {
        int all = 0;
        for (int num : nums) {
            all += num;
        }
        return all%k;
    }


    class Item{
        int num;
        Map<Integer,Number> childNum = new HashMap<>();
    }
    public List<Integer> findAllPeople(int n, int[][] meetings, int firstPerson) {
        Map<Integer,Item> itemMap = new HashMap<>();
        for(int i=0;i<meetings.length;i++){
            Item item1 = itemMap.getOrDefault(meetings[i][0],new Item());
            Item item2 = itemMap.getOrDefault(meetings[i][1],new Item());
            item1.num = meetings[i][0];
            item2.num = meetings[i][1];
        }
        return getFindPeople(firstPerson,itemMap);
    }

    private List<Integer> getFindPeople(int firstPerson, Map<Integer,Item> itemMap) {
        Set<Integer> peopleSet = new HashSet<>();
        peopleSet.add(firstPerson);
        Item startItem = itemMap.get(firstPerson);
        deepFind(startItem,peopleSet);
        return peopleSet.stream().toList();
    }

    private void deepFind(Item startItem, Set<Integer> peopleSet) {

    }
    public int minDeletionSize(String[] strs) {
        int ans = 0;
        int n = strs[0].length();
        for(int i = 0;i<n;i++){
            for(int j = 1;j<strs.length;j++){
                if(strs[j].charAt(i)<strs[j-1].charAt(i)){
                    ans++;
                    break;
                }
            }
        }
        return ans;
    }
}
