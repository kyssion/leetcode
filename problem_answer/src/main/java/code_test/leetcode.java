package code_test;

import leetcode.util.ListNode;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class leetcode {
    public int lengthOfLongestSubstring(String s) {
        int[] map = new int[1000];
        int length = 0;
        int start = 0;
        int end = 0;
        char[] item = s.toCharArray();
        while(end<item.length){
            if(map[item[end]]==0){
                map[item[end]]++;
                end++;
                length = Math.max(end-start,length);
            }else{
                map[item[start]]--;
                start++;
            }
        }
        return Math.max(end-start,length);
    }
}
