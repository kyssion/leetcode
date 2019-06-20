package kyssion.leetcode.num201_250;

public class code205_同构字符串 {

    public static void main(String[] args) {
        System.out.println(new code205_同构字符串().isIsomorphic(
                "ab", "aa"
        ));
    }

    public boolean isIsomorphic(String s, String t) {
        return ans(s,t)&&ans(t,s);
    }

    public boolean ans(String s,String t){
        if (t == null) {
            return s == null;
        }
        if (s == null) {
            return false;
        }

        char[] map = new char[256];
        for (int a = 0; a < s.length(); a++) {
            if(map[(int)(s.charAt(a))]==0){
                map[(int)(s.charAt(a))]=t.charAt(a);
                map[(int)(t.charAt(a))]=s.charAt(a);
            }else{
                if(t.charAt(a)!=map[(int)(s.charAt(a))]){
                    return false;
                }
            }
        }
        return true;
    }
}
