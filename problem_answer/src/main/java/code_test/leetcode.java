package code_test;

import leetcode.util.ListNode;

import java.util.*;

public class leetcode {

    public static void main(String[] args) {
        System.out.println(new leetcode().lengthOfLongestSubstring(
                "pwwkew"
        ));
    }

    public int lengthOfLongestSubstring(String s) {
        int[] mapIndex = new int[500];
        int max = 0;
        int start = 0;
        for(int a=0;a<s.length();a++){
            if(mapIndex[s.charAt(a)]==0||mapIndex[s.charAt(a)]-1<start){
                max = Math.max(a-start+1,max);
            }else{
                start = mapIndex[s.charAt(a)];
            }
            mapIndex[s.charAt(a)]=a+1;
        }
        return max;
    }
}
