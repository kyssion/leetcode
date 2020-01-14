package leetcode.num300_350;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

/**
 * 这道题的意思是构建一个图然后 遍历它每次都是选取一个最小的起始位置然后清楚
 *
 * 比如这个图
 *   _____________
 *   |_____      |
 *   |    |      |
 *  AAA - BBB - DDD
 *     |-CCC /
 */
public class code332_重新安排行程_这道题目有bug_ {

    public static void main(String[] args) {
        test2();
    }

    public static void test2(){
        List<List<String>> item = new ArrayList<>();
        List<String> ans1 = new ArrayList<>();
        ans1.add("JFK");
        ans1.add("MUC");
        List<String> ans2 = new ArrayList<>();
        ans2.add("JFK");
        ans2.add("NUC");
        List<String> ans3 = new ArrayList<>();
        ans3.add("MUC");
        ans3.add("AAA");
        List<String> ans4 = new ArrayList<>();
        ans4.add("NUC");
        ans4.add("AAA");
        List<String> ans5 = new ArrayList<>();
        ans5.add("AAA");
        ans5.add("JFK");
        item.add(ans1);
        item.add(ans2);
        item.add(ans3);
        item.add(ans4);
        item.add(ans5);
        System.out.println(new code332_重新安排行程_这道题目有bug_().findItinerary(item));
    }

    public static void test1(){
        List<List<String>> item = new ArrayList<>();
        List<String> ans1 = new ArrayList<>();
        ans1.add("MUC");
        ans1.add("LHR");
        List<String> ans2 = new ArrayList<>();
        ans2.add("JFK");
        ans2.add("MUC");
        List<String> ans3 = new ArrayList<>();
        ans3.add("SFO");
        ans3.add("SJC");
        List<String> ans4 = new ArrayList<>();
        ans4.add("LHR");
        ans4.add("SFO");
        item.add(ans1);
        item.add(ans2);
        item.add(ans3);
        item.add(ans4);
        System.out.println(new code332_重新安排行程_这道题目有bug_().findItinerary(item));
    }

    /**
     * 广度优先搜索超时
     */
    List<String> list;
    int length;
    boolean[] isUsed;
    public List<String> findItinerary2(List<List<String>> tickets) {
        list = new ArrayList<>(4);
        isUsed = new boolean[tickets.size()];
        ansList(tickets, "JFK", new LinkedList<String>());
        List<String> ans = new ArrayList<>();
        for (int a = 0; a < length; a++) {
            ans.add(list.get(a));
        }
        return ans;
    }

    private void ansList(List<List<String>> tickets, String jfk, LinkedList<String> deque) {
        deque.addLast(jfk);
        boolean findUse = false;
        for (int i = 0; i < tickets.size(); i++) {
            if (!isUsed[i]) {
                if (jfk.equals(tickets.get(i).get(0))) {
                    findUse = true;
                    isUsed[i] = true;
                    ansList(tickets, tickets.get(i).get(1), deque);
                    isUsed[i] = false;
                }
            }
        }
        if (!findUse) {
            if (length < deque.size()) {
                list = new ArrayList<>(deque);
                length = deque.size();
            } else if (length == deque.size()) {
                int newlength = 0;
                for (String item : deque) {
                    if (item.equals(list.get(newlength))) {
                        newlength++;
                    } else if (item.compareTo(list.get(newlength)) < 0) {
                        list = new ArrayList<>(deque);
                        length = deque.size();
                        break;
                    }else{
                        break;
                    }
                }
            }
        }
        deque.removeLast();
    }


    static Map<String, PriorityQueue<String>> map = new HashMap<String, PriorityQueue<String>>();
    static List<String> list2 = new ArrayList<String>();

    public static List<String> findItinerary(List<List<String>> tickets) {
        map.clear();
        list2.clear();
        for (List<String> strings : tickets) {
            if (map.containsKey(strings.get(0))){
                map.get(strings.get(0)).add(strings.get(1));
            }else{
                PriorityQueue<String> pqt = new PriorityQueue<String>();
                pqt.add(strings.get(1));
                map.put(strings.get(0),pqt);
            }
        }

        dfs("JFK");
        Collections.reverse(list2);
        return list2;
    }

    public static void dfs(String s){
        if (map.containsKey(s) == false){
            list2.add(s);
            return;
        }
        PriorityQueue<String> pq = map.get(s);
        if (pq.size() == 0){
            list2.add(s);
            return;
        }else{
            while(pq.size() != 0){
                dfs(pq.poll());
            }
            list2.add(s);
        }
    }
}
