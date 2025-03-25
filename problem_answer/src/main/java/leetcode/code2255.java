package leetcode;

import java.util.HashSet;
import java.util.Set;

public class code2255 {
    public static void main(String[] args) {

    }
    public int countPrefixes(String[] words, String s) {

        int sum = 0;
        for (String word : words) {

            if (s.startsWith(word)) {
                sum++;
            }
        }
        return sum;
    }
    public int countPrefixesV3(String[] words, String s) {

        int sum = 0;
        for (String word : words) {

            if (startsWith(word,s)) {
                sum++;
            }
        }
        return sum;
    }
    public boolean startsWith(String word, String s){
        if(word.length()>s.length()){
            return false;
        }
        for (int i = 0; i < word.length(); i++) {
            if(word.charAt(i)!=s.charAt(i)){
                return false;
            }
        }
        return true;
    }
    public int countPrefixesV2(String[] words, String s) {
        Set<String> item = new HashSet<String>();
        for (int i = 0; i < s.length(); i++) {
            item.add(s.substring(0, i + 1));
        }
        int count = 0;
        for (String word : words) {
            if (item.contains(word)) {
                count++;
            }
        }
        return count;
    }
}
