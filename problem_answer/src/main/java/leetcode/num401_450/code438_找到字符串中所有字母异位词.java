package leetcode.num401_450;

import leetcode.util.ShowUtil;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * 双指针
 */
public class code438_找到字符串中所有字母异位词 {

    public static void main(String[] args) {
        List<Integer> item = new code438_找到字符串中所有字母异位词().findAnagrams("abab","ab");
        ShowUtil.showList(item,false);
    }

    public List<Integer> findAnagrams(String s, String p) {
        char[] sArr = s.toCharArray();
        int[] map = new int[26];
        int[] item = new int[26];
        int start = 0;
        int end = 0;
        for (int a=0;a<p.length();a++){
            map[p.charAt(a)-'a']++;
        }
        List<Integer> ans = new ArrayList<>();
        while(end<sArr.length){
            int key = sArr[end]-'a';
            if(map[key]==0){
                Arrays.fill(item,0);
                end++;
                start=end;
            }else{
                if(item[key]<map[key]){
                    item[key]++;
                    end++;
                }else{
                    item[sArr[start]-'a']--;
                    start++;
                    continue;
                }
            }
            if(end-start==p.length()){
                ans.add(start);
            }
        }
        return ans;
    }
}
