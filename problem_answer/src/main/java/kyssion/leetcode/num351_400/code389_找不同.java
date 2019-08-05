package kyssion.leetcode.num351_400;

public class code389_找不同 {
    public static void main(String[] args) {
        System.out.println(new code389_找不同().findTheDifference(
                "adbc","abc"
        ));
    }

    //1、字符串替换法：
    public static char findTheDifference(String s, String t) {
        for(Character c : s.toCharArray()){
            t = t.replaceFirst(c.toString(),"");
        }
        return t.toCharArray()[0];
    }

    //2、Map计数法：
    public char findTheDifference2(String s, String t) {
        int[] map = new int[26];
        char[] arr = s.toCharArray();
        for (int a=0;a<s.length();a++){
            map[arr[a]-'a']++;
        }
        char[] arr2 = t.toCharArray();
        for (int a=0;a<t.length();a++){
            map[arr2[a]-'a']--;
        }
        for (int a=0;a<26;a++){
            if(map[a]!=0){
                return (char) ('a'+a);
            }
        }
        return 0;
    }

    //3、字符串ASCII差值法：
    public static char findTheDifference3(String s, String t) {
        int sCount = 0;
        int tCount = 0;
        for (Character c : s.toCharArray()) {
            sCount += c;
        }
        for (Character c : t.toCharArray()) {
            tCount += c;
        }
        return (char)(tCount - sCount);
    }

    //4、异或法：

    public static char findTheDifference4(String s, String t) {
        int result = 0;
        for (Character c : s.toCharArray()) {
            result^=c;
        }

        for (Character c : t.toCharArray()) {
            result^=c;
        }
        return (char)result;
    }


}
