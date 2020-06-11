package leetcode.num451_500;

public class code467_环绕字符串中唯一的子字符串 {

    public static void main(String[] args) {
        System.out.println(new code467_环绕字符串中唯一的子字符串().findSubstringInWraproundString(
                "zab"
        ));
    }

    public int findSubstringInWraproundString(String p) {
        if(p.length()==0){
            return 0;
        }
        boolean[][] map = new boolean[26][26];
        int index = 1;
        char[] ans = p.toCharArray();
        map[ans[0]-'a'][ans[0]-'a'] = true;
        for(int a=1,before=0;a<p.length();a++){
            if(ans[a-1]!='z'&&ans[a]!=ans[a-1]+1||ans[a-1]=='z'&&ans[a]!='a'){
                before = a;
            }
            int start = a;
            while(start>=before){
                if(!map[ans[start]-'a'][ans[a]-'a']){
                    map[ans[start]-'a'][ans[a]-'a'] = true;
                    index++;
                }
                start--;
            }
            if(before-a+1>=26){
                return 26*26;
            }
        }
        return index;
    }
}
