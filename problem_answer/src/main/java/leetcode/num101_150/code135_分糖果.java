package leetcode.num101_150;

import java.util.*;

public class code135_分糖果 {

    public static void main(String[] args) {
        System.out.println(new code135_分糖果().candy(new int[]{
               1,2,3,4,5,6,7,4,3,2,1
        }));
    }

    // todo 这一题想写的优美 ， 我的卡点是就是转角不知道怎么处理好，其实吧 ， 用假设原则就行了， 位置的地方就直接假设值为x然后循环就行了
    public int candy2(int[] ratings) {
        int i = 1;
        int tryNum = 1;
        int ans= 0;
        while(i<ratings.length){
            if(ratings[i]>ratings[i-1]){
                ans = ans + tryNum;
                tryNum++;
                i++;
                continue;
            }
            if(ratings[i]==ratings[i-1]){
                ans = ans+tryNum;
                tryNum = 1;
                i++;
                continue;
            }
            int left = i-1;
            while(i<ratings.length && ratings[i]<ratings[i-1]){
                i++;
            }
            int right = i-1;
            ans = ans + (1+right-left)*(right-left)/2-1+Math.max(tryNum,right-left+1);
            tryNum=1;
        }
        return ans+tryNum;
    }

    // 思路混乱
    public int candy(int[] ratings) {
        if(ratings.length==0){
            return 0;
        }
        int before=1;
        int downLoadLength=1;
        int topNum = 1;
        int allPice=1;
        for (int a=1;a<ratings.length;a++){
            if(ratings[a]>ratings[a-1]){
                allPice+=++before;
                downLoadLength=1;
                topNum = before;
            } else if(ratings[a]==ratings[a-1]){
                downLoadLength=1;
                before=1;
                allPice+=1;
                topNum = 1;
            }
            else{
                if(before!=1){
                    allPice+=1;
                    downLoadLength++;
                }else{
                    if(downLoadLength<topNum){
                        allPice+=downLoadLength++;
                    }else{
                        allPice+=++downLoadLength;
                        topNum++;
                    }
                }
                before=1;
            }
        }
        return allPice;
    }
}
class Solution {
    public List<String> wordBreak(String s, List<String> wordDict) {
        LinkedList<String>[] dp = new LinkedList[s.length() + 1];
        LinkedList<String> initial = new LinkedList<>();
        initial.add("");
        dp[0] = initial;
        for (int i = 1; i <= s.length(); i++) {
            LinkedList<String> list = new LinkedList<>();
            for (int j = 0; j < i; j++) {
                if (dp[j].size() > 0 && wordDict.contains(s.substring(j, i))) {
                    for (String l : dp[j]) {
                        list.add(l + (l.equals("") ? "" : " ") + s.substring(j, i));
                    }
                }
            }
            dp[i] = list;
        }
        return dp[s.length()];
    }
}


//单词拆分2 玄学

class Solution3 {
    public List<String> wordBreak(String s, List<String> wordDict) {
        List<String>[] v = new List[s.length() + 1];
        HashSet<String> set = new HashSet<>(wordDict);
        return recursive(v, 0, s, set);
    }

    public List<String> recursive(List<String>[] v, int start, String s, HashSet<String> wordDict){
        if(v[start] == null) v[start] = new ArrayList<>();
        for (int i = start; i < s.length(); i++) {
            if(v[i+1] != null && v[i+1].isEmpty()) continue;
            String curStr = s.substring(start, i + 1);
            if (wordDict.contains(curStr)) {
                if(i + 1 != s.length()) {
                    if (v[i + 1] == null)
                        v[i + 1] = recursive(v, i + 1, s, wordDict);
                    for (String temp : v[i + 1]) {
                        v[start].add(curStr + " " + temp);
                    }
                }
                else v[start].add(curStr);
            }
        }
        return v[start];
    }
}