package leetcode.num1100_1150;

public class code1160_拼写单词 {

    public static void main(String[] args) {
    }

    static class Solution1 {
        public int countCharacters(String[] words, String chars) {
            int ans = 0;
            int[] map = new int[26];
            for (int a=0;a<chars.length();a++){
                map[chars.charAt(a)-'a']++;
            }
            for (String item : words){
                int[] mapNow = new int[26];
                int add = 0;
                for(int a=0;a<item.length();a++){
                    int index = item.charAt(a)-'a';
                    mapNow[index]++;
                    if(mapNow[index]<=map[index]){
                        add++;
                    }else{
                        add=0;
                        break;
                    }
                }
                ans+=add;
            }
            return ans;
        }
    }
}
