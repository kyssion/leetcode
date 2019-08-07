package kyssion.leetcode.num351_400;

public class code392_判断子序列 {

    public static void main(String[] args) {
        System.out.println(new code392_判断子序列()
        .isSubsequence("abc","ahbgdc"));
    }

    public boolean isSubsequence(String s, String t) {
        int[] map = new int[26];
        char[] arrt = t.toCharArray();
        char[] arrs = s.toCharArray();
        int sIndex = 0;
        int tIndex = 0;
        while(sIndex<arrs.length&&tIndex<arrt.length){
            if(arrs[sIndex]==arrt[tIndex]){
                sIndex++;
            }
            tIndex++;
        }
        return sIndex==arrs.length;
    }
    public boolean isSubsequence2(String s, String t) {
        int index = -1;
        for (char c : s.toCharArray()){
            index = t.indexOf(c, index+1);
            if (index == -1) return false;
        }
        return true;
    }
}
