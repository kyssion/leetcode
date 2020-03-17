package leetcode.num151_200;

public class code159_至多包含两个不同字符的最长子串 {

    public static void main(String[] args) {
        System.out.println(new code159_至多包含两个不同字符的最长子串().lengthOfLongestSubstringTwoDistinct(
                "aac"
        ));
    }

    public int lengthOfLongestSubstringTwoDistinct(String s) {
        char i=0;
        char j=0;
        int iI=-1;
        int jI=-1;
        int start = 0;
        int maxLength = 0;
        for (int a=0;a<s.length();a++){
            if(i==s.charAt(a)){
                iI = a;
            }else if(j == s.charAt(a)){
                jI = a;
            } else if(i==0){
                i = s.charAt(a);
                iI++;
            }else if(j==0){
                j = s.charAt(a);
                jI = a;
            }else{
                if(i==s.charAt(a)){
                    iI = a;
                }else if(j==s.charAt(a)){
                    jI++;
                }else{
                    if(iI<jI){
                        start=iI+1;
                        i = s.charAt(a);
                        iI = a;
                    }else{
                        start = jI+1;
                        j = s.charAt(a);
                        jI = a;
                    }
                }
            }
            maxLength = Math.max(maxLength,Math.max(jI,iI)-start+1);
        }
        return maxLength;
    }
}
