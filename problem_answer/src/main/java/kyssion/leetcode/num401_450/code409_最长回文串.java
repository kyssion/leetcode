package kyssion.leetcode.num401_450;

public class code409_最长回文串 {

    public static void main(String[] args) {
        System.out.println(new code409_最长回文串().longestPalindrome("abbcccddddeeeeeAABBBBCCCCCCCCC"));
    }

    public int longestPalindrome(String s) {
        int[] lowMap = new int[26];
        int[] upMap = new int[26];
        char[] item = s.toCharArray();
        for (char i : item){
            if(i>='a'&&i<='z'){
                lowMap[i-'a']++;
            }else{
                upMap[i-'A']++;
            }
        }

        int all = 0;
        int i=0;
        for(int a: lowMap){
            if(a%2==0){
                all+=a;
            }else{
                all+=a-1;
                i=1;
            }
        }
        for(int a: upMap){
            if(a%2==0){
                all+=a;
            }else{
                all+=a-1;
                i=1;

            }
        }
        return  i+all;
    }
}
