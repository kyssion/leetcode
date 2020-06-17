package leetcode.num700_750;

public class code771_宝石和石头 {
    public int numJewelsInStones(String J, String S) {
        boolean[] smallNum = new boolean[26];
        boolean[] bigNum = new boolean[26];
        char[] jarr = J.toCharArray();
        for (char i : jarr){
            if(i>='a'&&i<='z'){
                smallNum[i-'a']=true;
            }else{
                bigNum[i-'A']=true;
            }
        }
        int all = 0;
        jarr = S.toCharArray();
        for (char i : jarr){
            if(i>='a'&&i<='z'){
                if(smallNum[i-'a']){
                    all++;
                }
            }else{
                if(bigNum[i-'A']){
                    all++;
                }
            }
        }
        return all;
    }
}
