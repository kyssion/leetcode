package leetcode.num151_200;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public class code187_DNA重复序列 {
    class Solution {
        List<String> ans = new ArrayList<>() ;
        HashSet<String> set = new HashSet<>() ;
        public List<String> findRepeatedDnaSequences(String s) {
            if(s == null) return ans ;
            int len = s.length() ;
            if(len <= 10) return ans ;
            for(int i = 0 ; i + 10 <= len ; i++){
                String temp = s.substring(i,i+10) ;
                if(set.add(temp)){
                    continue ;
                }else if(!ans.contains(temp)){
                    ans.add(temp) ;
                }
            }
            return ans ;
        }
    }
}
